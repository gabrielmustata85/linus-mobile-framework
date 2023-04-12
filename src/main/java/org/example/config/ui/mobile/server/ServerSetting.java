package org.example.config.ui.mobile.server;

import lombok.Data;
import org.example.enums.AutomationType;
import org.example.enums.Protocol;
import org.example.enums.TargetProviders;

import java.util.List;

import static org.example.enums.TargetProviders.LOCAL;
import static org.example.util.StringUtils.interpolate;

/**
 * Appium Server settings.
 */
@Data
public class ServerSetting {
    private List<String> allowInsecure;
    private AndroidSetting android;
    private String appiumPath;
    private String basePath = "/wd/hub";
    private AutomationType driver;
    private boolean external;
    private String host;
    private IOSSetting ios;
    private String nodePath;
    private String password;
    private int port;
    private Protocol protocol;
    private boolean sessionOverride = true;
    private TargetProviders target = LOCAL;
    private int timeout = 30;
    private String userName;

    /**
     * Gets cloud password.
     *
     * @return the cloud password
     */
    public String getPassword() {
        return interpolate(this.password);
    }

    /**
     * Gets cloud user name.
     *
     * @return the cloud username.
     */
    public String getUserName() {
        return interpolate(this.userName);
    }
}
