# ベースイメージを指定
FROM nginx:1.26.0

# 設定ファイルをコンテナ内にコピーする
COPY nginx.conf /etc/nginx/nginx.conf
COPY conf.d /etc/nginx/conf.d

# ポートを開放
EXPOSE 80