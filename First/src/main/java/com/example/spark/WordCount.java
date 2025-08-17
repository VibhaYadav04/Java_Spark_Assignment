package com.example.spark;

import org.apache.spark.SparkConf;
import org.apache.spark.api.java.JavaRDD;
import org.apache.spark.api.java.JavaPairRDD;
import org.apache.spark.api.java.JavaSparkContext;
import scala.Tuple2;

public class WordCount {
    public static void main(String[] args) {
        // Check input arguments
        if (args.length < 1) {
            System.err.println("Usage: WordCount <input file>");
            System.exit(1);
        }

        // Create Spark Configuration and Context
        SparkConf conf = new SparkConf().setAppName("WordCount").setMaster("local[*]");
        JavaSparkContext sc = new JavaSparkContext(conf);

        // Load input file
        JavaRDD<String> input = sc.textFile(args[0]);

        // Split each line into words
        JavaRDD<String> words = input.flatMap(line -> java.util.Arrays.asList(line.split("\\s+")).iterator());

        // Count each word
        JavaPairRDD<String, Integer> counts = words
                .mapToPair(word -> new Tuple2<>(word, 1))
                .reduceByKey((a, b) -> a + b);

        // Print results to terminal
        counts.collect().forEach(System.out::println);

        // Stop Spark
        sc.close();
    }
}
