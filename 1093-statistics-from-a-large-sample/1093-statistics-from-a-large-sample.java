
class Solution {
    public double[] sampleStats(int[] count) {
        double min = -1;
        double max = -1;
        double sum = 0;
        int total = 0;
        int mode = 0;
        int maxFreq = 0;

        for (int i = 0; i < count.length; i++) {
            if (count[i] > 0) {
                if (min == -1) {
                    min = i;
                }

                max = i;
                sum += (long) i * count[i];
                total += count[i];

                if (count[i] > maxFreq) {
                    maxFreq = count[i];
                    mode = i;
                }
            }
        }

        double mean = sum / total;

        int mid1 = (total + 1) / 2;
        int mid2 = (total + 2) / 2;

        int cumulative = 0;
        double median = 0;

        for (int i = 0; i < count.length; i++) {
            cumulative += count[i];

            if (cumulative >= mid1 && median == 0) {
                median += i;
            }

            if (cumulative >= mid2) {
                median += i;
                break;
            }
        }

        median /= 2.0;

        return new double[]{min, max, mean, median, mode};
    }
}
