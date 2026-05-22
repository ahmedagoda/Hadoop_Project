import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class CountryCombiner extends Reducer<Text, Text, Text, Text> {

    @Override
    public void reduce(Text key, Iterable<Text> values, Context context)
            throws IOException, InterruptedException {

        int userCount = 0;
        int totalActivity = 0;

        for (Text val : values) {
            String v = val.toString();
            if (v.startsWith("SUM:")) {
                String[] parts = v.substring(4).split(",");
                userCount += Integer.parseInt(parts[0]);
                totalActivity += Integer.parseInt(parts[1]);
            } else {
                String[] parts = v.split(":");
                if (parts.length == 2) {
                    userCount++;
                    totalActivity += Integer.parseInt(parts[1]);
                }
            }
        }

        context.write(key, new Text("SUM:" + userCount + "," + totalActivity));
    }
}
