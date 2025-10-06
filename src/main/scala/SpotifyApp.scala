import org.apache.spark.sql.{Dataset, Row, SparkSession}

/**
 * Link: https://www.kaggle.com/datasets/nabihazahid/spotify-dataset-for-churn-analysis
 * Polecenie: Zbadać jaki jest związek między subskrypcją a intensywnością korzystania ze Spotify:
 *  a. częstotliwością przeskakiwania między piosenkami,
 *  b. liczbą przesłuchanych piosenek dziennie,
 *  c. ilością czasu jaki użytkownicy poświęcili na przesłuchanie
 */
object SpotifyApp {

  def main(args: Array[String]): Unit ={
    val spark: SparkSession = SparkSession.builder()
      .appName("akademia-bigdata")
      .master("local[*]")
      .getOrCreate()

    val path: String = "/Users/maro/Documents/datasets/zadania tygodniowe w Akademii/spotify_churn_dataset.csv"
    val spotifyUsersDF: Dataset[Row] = spark.read
      .option("header", "true")
      .option("inferSchema", "true")
      .csv(path)

    spotifyUsersDF.show(false)
    spotifyUsersDF.printSchema()

    spotifyUsersDF.groupBy("subscription_type").count().show()
    println("elo mordo")
  }
}
