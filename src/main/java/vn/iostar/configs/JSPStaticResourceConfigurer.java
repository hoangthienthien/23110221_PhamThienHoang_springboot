package vn.iostar.configs;

import org.apache.catalina.Context;
import org.apache.catalina.Lifecycle;
import org.apache.catalina.LifecycleEvent;
import org.apache.catalina.LifecycleListener;
import org.apache.catalina.WebResourceRoot;
import org.springframework.util.ResourceUtils;

import java.net.URI;
import java.net.URL;

/**
 * Cấu hình cho phép Tomcat nhúng nhận diện và load tài nguyên JSP
 * nằm trong thư mục META-INF của ứng dụng Spring Boot.
 *
 * Đặt file này trong src/main/java/vn/iostar/configs/
 */
public class JSPStaticResourceConfigurer implements LifecycleListener {

    private final Context context;
    private final String subPath = "/META-INF";

    public JSPStaticResourceConfigurer(Context context) {
        this.context = context;
    }

    @Override
    public void lifecycleEvent(LifecycleEvent event) {
        // Chỉ thực thi khi Tomcat gửi sự kiện CONFIGURE_START
        if (!Lifecycle.CONFIGURE_START_EVENT.equals(event.getType())) {
            return;
        }

        final URL finalLocation = getUrl();
        // Đăng ký META-INF như một nguồn tài nguyên JSP cho Tomcat
        this.context.getResources().createWebResourceSet(
                WebResourceRoot.ResourceSetType.RESOURCE_JAR,
                "/",
                finalLocation,
                subPath
        );
    }

    private URL getUrl() {
        final URL location = this.getClass().getProtectionDomain().getCodeSource().getLocation();

        if (ResourceUtils.isFileURL(location)) {
            // Khi chạy bằng chế độ exploded (maven/IDE)
            return location;
        } else if (ResourceUtils.isJarURL(location)) {
            try {
                // Khi chạy dạng fat jar, chuyển nested path thành jar:file:...!/
                String locationStr = location.getPath()
                        .replaceFirst("^nested:", "")
                        .replaceFirst("/!BOOT-INF/classes/!/$", "!/");

                return new URI("jar:file", locationStr, null).toURL();
            } catch (Exception e) {
                throw new IllegalStateException(
                        "Unable to add new JSP source URI to tomcat resources", e);
            }
        } else {
            throw new IllegalStateException(
                    "Cannot add tomcat resources, unhandleable url: " + location);
        }
    }
}
