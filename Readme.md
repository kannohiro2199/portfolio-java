# Web開発ポートフォリオサンプル Java
Web開発のポートフォリオを作成するためのサンプルコードです。

## 説明
- ポートフォリオ開発を素早く開始できることを目的としています。
- Devcontainerでの開発を想定しているため、Dockerのインストールが必須です。
- フレームワークはSpring Bootを使用しています。
- Dockerfileを用意しているため、本番環境へのデプロイが容易です。
- Visual Studio Code上での開発を想定しています。
- Ubuntu 22.04.4 LTSで動作を確認しています。

## 事前準備
1. Dockerインストール(Ubuntuの例)
    - [公式](https://docs.docker.com/engine/install/)より抜粋
        ```bash
        # Add Docker's official GPG key:
        sudo apt-get update
        sudo apt-get install ca-certificates curl
        sudo install -m 0755 -d /etc/apt/keyrings
        sudo curl -fsSL https://download.docker.com/linux/ubuntu/gpg -o /etc/apt/keyrings/docker.asc
        sudo chmod a+r /etc/apt/keyrings/docker.asc

        # Add the repository to Apt sources:
        echo \
        "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.asc] https://download.docker.com/linux/ubuntu \
        $(. /etc/os-release && echo "$VERSION_CODENAME") stable" | \
        sudo tee /etc/apt/sources.list.d/docker.list > /dev/null
        sudo apt-get update
        sudo apt-get install docker-ce docker-ce-cli containerd.io docker-buildx-plugin docker-compose-plugin

        # Setting to omit sudo:
        sudo groupadd docker
        sudo usermod -aG docker $USER
        newgrp docker
        ```

2. 本リポジトリをcloneする
    ```bash
    git clone https://github.com/tatsu-mi/portfolio_sample_java.git
    ```
3. vscodeに以下の拡張機能をインストール
    - Remote Development

## 開発方法
1. 開発コンテナ(Devcontainer)で開き直す

    ![alt text](doc/reopen_in_container.png)

    ※ワークスペースで開いていない場合、`ファイル ＞ ファイルでワークスペースを開く` より  
    　`/app/.vscode/portfolio_sample_java.code-workspace`を選択して開き直す  
    　以下のように、VSCodeのタイトル部分に(ワークスペース)と記載があれば、問題ない

    ![alt text](doc/workspace.png)
2. ソースファイルの編集
    - ```sample/src/```以下にソースファイルがある
2. デバッグ方法
    - f5キーもしくはvscodeの左メニューの「実行とデバッグ」より実行
3. Webページのアクセス方法
    - http://localhost:8080/sample/ にアクセスし、以下の情報でログインする
        - ユーザー：user
        - パスワード：password

        ![alt text](doc/login.png)
4. DBの参照方法
    - http://localhost:8080/db-manager/ にアクセスし、以下の情報でログインする(pgadmin 4)
        - ユーザー：admin@pgadmin.org
        - パスワード：admin

        ![alt text](doc/pgadmin.png)

## 本番デプロイ方法
1. 公開用サーバーに本リポジトリをcloneする
2. 以下のコマンドを実行
    ```bash
    make up
    ```
3. 以下のコマンドでサービスが起動しているか確認
    ```bash
    make status
    make log
    ```
4. 終了する時は以下のコマンドを実行する
    ```bash
    make down
    ```
