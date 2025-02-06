# 第一ステージ: Gradleを使用してWARファイルをビルド
FROM gradle:8.12.1-jdk21 AS build

# 作業ディレクトリを設定
WORKDIR /app

# ソースファイルをコピー
COPY ./sample /app

# ビルド
RUN gradle clean build --no-daemon

# 第二ステージ: Tomcatを使用してWARファイルをデプロイ
FROM tomcat:11.0.2-jdk21

# 作業ディレクトリを設定
WORKDIR /usr/local/tomcat

# warファイルをコピー
COPY --from=build /app/build/libs/sample-0.0.1-SNAPSHOT.war /usr/local/tomcat/webapps/sample.war

# ポート指定
EXPOSE 8080

# 実行
CMD ["catalina.sh", "run"]
