# Country-Based User Activity Partitioning (Hadoop MapReduce)

A high-performance **Hadoop MapReduce** application written in Java. It processes user activity logs and partitions the records based on Arab countries, utilizing a custom **Partitioner**, **Combiner**, and **Reducer** to optimize performance and reduce network overhead.

---

## 🚀 System Architecture

```mermaid
graph TD
    Input[SampleData.txt] --> Mapper[CountryMapper]
    Mapper -->|Key: Country Name| Partitioner[CountryPartitioner]
    Partitioner -->|Local Aggregation| Combiner[CountryCombiner]
    Combiner -->|Shuffle & Sort| Reducer[CountryReducer]
    Reducer --> Output[Part-r-XXXXX Output Files]
```

### 🧩 Components & Flow

1. **Mapper (`CountryMapper.java`)**: 
   * Reads raw log records in comma-separated format: `UserID,CountryName,ActivityScore,Date`.
   * Cleans, validates, and splits data.
   * Emits `CountryName` as key and `UserID:ActivityScore` as value.
   
2. **Partitioner (`CountryPartitioner.java`)**: 
   * Routes records to one of the **20 different partition groups** based on specific Arab countries (Egypt, Saudi Arabia, UAE, etc.).
   * Handles non-specified countries using a hash-code based fallback modulo division.

3. **Combiner (`CountryCombiner.java`)**: 
   * Acts as a **Local Reducer** on map tasks to group intermediate values by key.
   * Aggregates `UserCount` and `ActivityScore` locally, emitting a summarized `SUM:UserCount,TotalActivity` string to minimize network shuffle bottleneck.

4. **Reducer (`CountryReducer.java`)**: 
   * Processes the shuffled key-value pairs (which may or may not be aggregated by the Combiner).
   * Calculates the final **Unique Users** count and **Total Activity Score** per country.
   * Writes the final tab-separated report for each partition.

5. **Driver (`CountryDriver.java`)**: 
   * Orchestrates the Job Configuration.
   * Sets Mapper, Partitioner, Combiner, Reducer, and output key-value types.
   * Configures 20 parallel reduce tasks to output partitions separately.

---

## 📊 Data Schema & Example

### Input File (`SampleData.txt`)
Comma-separated values representing user activity logs:
```csv
EGY-000003,Egypt,121,2019-02-24
UAE-000007,UAE,463,2018-06-27
LBY-000010,Libya,349,2023-05-07
```

### Output File Format
Tab-separated keys and aggregated metrics:
```text
Egypt       Users: 5    Total Activity: 802
UAE         Users: 8    Total Activity: 2488
```

---

## 🛠️ How to Compile and Run

### 1. Prerequisites
Ensure you have the following installed:
* Java JDK (version 8 or higher)
* Apache Hadoop (version 3.x)

### 2. Compile the Source Code
Compile the Java files using `javac` with the Hadoop classpath:
```bash
javac -classpath `hadoop classpath` -d . Country*.java
```

### 3. Create the JAR package
Package the compiled classes into a JAR file:
```bash
jar -cvf hadoop-activity-partitioning.jar *.class
```

### 4. Run on Hadoop Cluster
Run the job using the `hadoop jar` command, providing the input dataset and output directory:
```bash
hadoop jar hadoop-activity-partitioning.jar CountryDriver /path/to/input/SampleData.txt /path/to/output_dir
```

---

## 🗂️ Project Structure

```text
hadoop_project/
├── CountryDriver.java         # Job Configuration and Driver Setup
├── CountryMapper.java         # Map implementation
├── CountryPartitioner.java    # Custom 20-partition routing
├── CountryCombiner.java       # Local optimization Combiner
├── CountryReducer.java        # Final Reducer aggregation
├── SampleData.txt             # Testing sample dataset
├── .gitignore                 # Excludes compiled files & IDE metadata
└── README.md                  # Comprehensive Documentation
```

---

## 👤 Author
* **GitHub**: [@ahmedagoda](https://github.com/ahmedagoda)
