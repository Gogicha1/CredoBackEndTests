package wiremock;

import com.github.tomakehurst.wiremock.WireMockServer;
import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;

public class WireMockManager {
    private static WireMockServer wireMockServer;

    public static void startServer() {
        wireMockServer = new WireMockServer(
                options()
                        .port(8080)
                        .usingFilesUnderClasspath("mocks")
        );

        wireMockServer.start();

        System.out.println("WireMock started on port 8080");
    }

    public static void stopServer() {
        if (wireMockServer != null) {
            wireMockServer.stop();
            System.out.println("WireMock stopped");
        }

    }
}