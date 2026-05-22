import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class CountryReducer extends Reducer<Text, Text, Text, Text> {

    @Override
    protected void reduce(Text key, Iterable<Text> values, Context context)
            throws IOException, InterruptedException {

        Set<String> users = new HashSet<>();
        int totalActivity = 0;
        int combinerUsers = 0;
        boolean usedCombiner = false;

        for (Text val : values) {
            String v = val.toString();
            if (v.startsWith("SUM:")) {
                usedCombiner = true;
                String[] parts = v.substring(4).split(",");
                combinerUsers += Integer.parseInt(parts[0]);
                totalActivity += Integer.parseInt(parts[1]);
            } else {
                String[] parts = v.split(":");
                if (parts.length == 2) {
                    users.add(parts[0]);
                    totalActivity += Integer.parseInt(parts[1]);
                }
            }
        }

        int finalUsers = usedCombiner ? combinerUsers : users.size();
        String result = "Users: " + finalUsers + "\tTotal Activity: " + totalActivity;
        context.write(key, new Text(result));
    }
}
