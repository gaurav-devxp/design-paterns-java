package dev.gaurav.patterns.structural.proxy;

/**
 * Subject interface in the Proxy pattern.
 *
 * <p><b>Pattern:</b> Proxy
 *
 * <p><b>Intent:</b> Provide a surrogate or placeholder for another object to control access to it.
 *
 * <p><b>Problem it solves:</b> Instantiating a {@link HighResolutionImage} immediately reads the
 * entire image file from disk — an expensive I/O operation. If the application displays a gallery
 * of 200 images, loading all of them upfront blocks startup and wastes memory for images the user
 * may never actually view. The {@link LazyImageProxy} defers loading until the moment the image
 * is actually displayed, keeping the application responsive.
 *
 * <p><b>Proxy variants:</b>
 * <ul>
 *   <li><b>Virtual Proxy</b> (used here) — defers expensive initialisation until needed</li>
 *   <li><b>Remote Proxy</b> — represents an object in a different address space (RMI, gRPC stub)</li>
 *   <li><b>Protection Proxy</b> — controls access based on permissions</li>
 *   <li><b>Caching Proxy</b> — caches results of expensive operations for repeated calls</li>
 *   <li><b>Logging/Monitoring Proxy</b> — records calls for auditing or metrics</li>
 * </ul>
 *
 * <p><b>Key distinction from Decorator:</b>
 * <ul>
 *   <li><b>Decorator</b> adds behaviour; the client chooses which decorators to apply.</li>
 *   <li><b>Proxy</b> controls access; typically the client does not know a proxy is in use.
 *       The proxy manages the lifecycle of the real subject itself.</li>
 * </ul>
 *
 * <p><b>When to use:</b>
 * <ul>
 *   <li>Lazy initialisation (Virtual Proxy): delay object creation until first use</li>
 *   <li>Access control: check permissions before delegating to the real subject</li>
 *   <li>Remote access: hide the complexity of network communication</li>
 *   <li>Caching: avoid repeating expensive computations or I/O</li>
 *   <li>Logging/monitoring: record interactions without modifying the real subject</li>
 * </ul>
 *
 * <p><b>Trade-offs:</b>
 * <ul>
 *   <li>Adds an extra indirection layer — response may be delayed on first access</li>
 *   <li>If the real subject changes its interface, the proxy must also be updated</li>
 * </ul>
 *
 * <p>Implementations: {@link HighResolutionImage} (real subject), {@link LazyImageProxy} (proxy).
 */
public interface ImageLoader {

    /**
     * Triggers loading (or verifies the image is loaded) and then renders the image.
     * Implementations may defer the actual disk read until this method is called.
     */
    void display();

    /** @return the image file path / URL */
    String getFilePath();

    /** @return the image width in pixels */
    int getWidth();

    /** @return the image height in pixels */
    int getHeight();

    /** @return {@code true} if the image data has been loaded into memory */
    boolean isLoaded();
}
