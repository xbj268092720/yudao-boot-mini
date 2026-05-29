package okhttp3.internal.http;

import io.rong.imlib.filetransfer.download.BaseRequest;

/* loaded from: classes3.dex */
public final class HttpMethod {
    public static boolean invalidatesCache(String str) {
        return str.equals(BaseRequest.METHOD_POST) || str.equals("PATCH") || str.equals(BaseRequest.METHOD_PUT) || str.equals("DELETE") || str.equals("MOVE");
    }

    public static boolean requiresRequestBody(String str) {
        return str.equals(BaseRequest.METHOD_POST) || str.equals(BaseRequest.METHOD_PUT) || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    public static boolean permitsRequestBody(String str) {
        return (str.equals(BaseRequest.METHOD_GET) || str.equals(BaseRequest.METHOD_HEAD)) ? false : true;
    }

    public static boolean redirectsWithBody(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean redirectsToGet(String str) {
        return !str.equals("PROPFIND");
    }

    private HttpMethod() {
    }
}
