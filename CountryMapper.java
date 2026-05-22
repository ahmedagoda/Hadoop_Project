import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.mapreduce.Mapper;

public class CountryMapper extends Mapper<LongWritable, Text, Text, Text> {

    private Text country = new Text();
    private Text userActivity = new Text();

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString().trim();

        if (line.isEmpty()) {
            context.getCounter("DataQuality", "EmptyLine").increment(1);
            return;
        }

        String[] fields = line.split(",");

        if (fields.length != 4) {
            context.getCounter("DataQuality", "Malformed").increment(1);
            return;
        }

        try {
            String userId      = fields[0].trim();
            String countryName = fields[1].trim();
            int activity       = Integer.parseInt(fields[2].trim());

            country.set(countryName);
            userActivity.set(userId + ":" + activity);

            context.write(country, userActivity);

        } catch (NumberFormatException e) {
            context.getCounter("DataQuality", "InvalidNumber").increment(1);
        }
    }
}
