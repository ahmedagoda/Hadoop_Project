import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Partitioner;

public class CountryPartitioner extends Partitioner<Text, Text> {

    @Override
    public int getPartition(Text key, Text value, int numPartitions) {

        if (numPartitions == 0) return 0;

        switch (key.toString().trim()) {
            case "Egypt":        return 0;
            case "Saudi Arabia": return 1;
            case "UAE":          return 2;
            case "Kuwait":       return 3;
            case "Qatar":        return 4;
            case "Jordan":       return 5;
            case "Lebanon":      return 6;
            case "Morocco":      return 7;
            case "Iraq":         return 8;
            case "Tunisia":      return 9;
            case "Algeria":      return 10;
            case "Oman":         return 11;
            case "Bahrain":      return 12;
            case "Libya":        return 13;
            case "Yemen":        return 14;
            case "Sudan":        return 15;
            case "Palestine":    return 16;
            case "Syria":        return 17;
            case "Mauritania":   return 18;
            case "Somalia":      return 19;
            default: return Math.abs(key.toString().trim().hashCode()) % numPartitions;
        }
    }
}
