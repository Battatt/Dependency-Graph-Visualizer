public class DependencyVisualizer {
    public static void main(String[] args) {
        try {
            Config config = parseArgs(args);
            config.printConfig();
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            printUsage();
            System.exit(1);
        }

    }

    private static Config parseArgs(String[] args) throws IllegalArgumentException {
        String packageName = "defaultPackage";
        String repositoryURL = "./defaultRepository";
        String mode = "local";
        String version = "1.0.0";

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-name":
                case "-n":
                    if (i + 1 >= args.length) {
                        throw new IllegalArgumentException("Missing value for " + args[i]);
                    }
                    packageName = args[++i];
                    break;

                case "-path":
                case "-p":
                    if (i + 1 >= args.length) {
                        throw new IllegalArgumentException("Missing value for " + args[i]);
                    }
                    repositoryURL = args[++i];
                    break;

                case "-mode":
                case "-m":
                    if (i + 1 >= args.length) {
                        throw new IllegalArgumentException("Missing value for " + args[i]);
                    }
                    mode = args[++i];
                    break;

                case "-version":
                case "-v":
                    if (i + 1 >= args.length) {
                        throw new IllegalArgumentException("Missing value for " + args[i]);
                    }
                    version = args[++i];
                    break;

                case "-help":
                case "-h":
                    printUsage();
                    break;

                default:
                    throw new IllegalArgumentException("Unknown option: " + args[i]);
            }
        }
        return new Config(packageName, repositoryURL, mode, version);
    }

    private static void printUsage() {
        System.out.println("Usage: java DependencyVisualizer [options]");
        System.out.println("Options:");
        System.out.println("  -n, -name     Package name to analyze");
        System.out.println("  -p, -path      Repository URL or file path");
        System.out.println("  -m, -mode      Repository mode (local, remote, test)");
        System.out.println("  -v, -version    Package version");
        System.out.println("  -h, -help            Show this help message");
    }
}
