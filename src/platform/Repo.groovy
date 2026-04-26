package platform

class Repo implements Serializable {

    static String workspaceFolder(String repoName) {
        return repoName.toLowerCase()
    }

    static String autoGenJobName(String repoName) {
        return "${repoName}/AutoGen"
    }
}