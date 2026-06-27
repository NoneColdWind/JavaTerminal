rootProject.name = "engine_new"

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // 使用本地 Maven 仓库（依赖已手动下载至此），避免远程仓库网络问题
        mavenLocal()
        maven("https://maven.aliyun.com/repository/public")
    }
}
