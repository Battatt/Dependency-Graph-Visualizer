import java.util.Arrays;

public class Config {
    private final String packageName;
    private final String repositoryURL;
    private final String mode;
    private final String version;

    public Config(String packageName, String repositoryURL, String mode, String version) throws IllegalArgumentException {
        this.packageName = packageName;
        this.repositoryURL = repositoryURL;
        this.mode = mode;
        this.version = version;
        validate();
    }

    public void printConfig() {
        System.out.println("==========================================");
        System.out.println("        CONFIGURATION PARAMETERS");
        System.out.println("==========================================");
        System.out.println("Package Name:    " + packageName);
        System.out.println("Repository URL:  " + repositoryURL);
        System.out.println("Mode:            " + mode);
        System.out.println("Version:         " + version);
        System.out.println("==========================================");
    }

    public void validate() throws IllegalArgumentException {
        if (packageName == null || packageName.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Package name cannot be empty");
        }
        if (repositoryURL == null || repositoryURL.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Repository URL/path cannot be empty");
        }
        if (!Arrays.asList("local", "remote", "test").contains(mode)) {
            throw new IllegalArgumentException("Error: Invalid mode. Must be one of: local, remote, test");
        }
        if (version == null || version.trim().isEmpty()) {
            throw new IllegalArgumentException("Error: Version cannot be empty");
        }
    }

    public String getPackageName() {
        return packageName;
    }

    public String getRepositoryURL() {
        return repositoryURL;
    }

    public String getMode() {
        return mode;
    }

    public String getVersion() {
        return version;
    }
}
