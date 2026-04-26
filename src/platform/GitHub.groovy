package platform

class GitHub implements Serializable {

    static String repoUrl(String repoName) {
        return "${Config.githubOrg()}/${repoName}.git"
    }
}