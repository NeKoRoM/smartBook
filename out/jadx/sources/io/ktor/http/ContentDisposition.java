package io.ktor.http;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0013\u0014B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/http/ContentDisposition;", "Lio/ktor/http/HeaderValueWithParameters;", "", "disposition", "", "Lio/ktor/http/HeaderValueParam;", "parameters", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "Companion", "Parameters", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ContentDisposition extends HeaderValueWithParameters {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final ContentDisposition f167636e;

    /* JADX INFO: renamed from: f */
    private static final ContentDisposition f167637f;

    /* JADX INFO: renamed from: g */
    private static final ContentDisposition f167638g;

    /* JADX INFO: renamed from: h */
    private static final ContentDisposition f167639h;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lio/ktor/http/ContentDisposition$Companion;", "", "<init>", "()V", "", "value", "Lio/ktor/http/ContentDisposition;", "a", "(Ljava/lang/String;)Lio/ktor/http/ContentDisposition;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ContentDisposition m146866a(String value) {
            Intrinsics.m151744j(value, "value");
            HeaderValueWithParameters.Companion companion = HeaderValueWithParameters.INSTANCE;
            HeaderValue headerValue = (HeaderValue) CollectionsKt.m151093G0(HttpHeaderValueParserKt.m146981b(value));
            return new ContentDisposition(headerValue.getValue(), headerValue.getParams());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lio/ktor/http/ContentDisposition$Parameters;", "", "<init>", "()V", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Parameters {

        /* JADX INFO: renamed from: a */
        public static final Parameters f167640a = new Parameters();

        private Parameters() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i3 = 2;
        f167636e = new ContentDisposition(C14170v8.h.f104164b, 0 == true ? 1 : 0, i3, 0 == true ? 1 : 0);
        f167637f = new ContentDisposition("mixed", 0 == true ? 1 : 0, i3, 0 == true ? 1 : 0);
        f167638g = new ContentDisposition("attachment", 0 == true ? 1 : 0, i3, 0 == true ? 1 : 0);
        f167639h = new ContentDisposition(MRAIDCommunicatorUtil.PLACEMENT_INLINE, 0 == true ? 1 : 0, i3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentDisposition(String disposition, List parameters) {
        super(disposition, parameters);
        Intrinsics.m151744j(disposition, "disposition");
        Intrinsics.m151744j(parameters, "parameters");
    }

    public /* synthetic */ ContentDisposition(String str, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? CollectionsKt.m151042n() : list);
    }

    /* JADX INFO: renamed from: d */
    public final String m146865d() {
        return getContent();
    }

    public boolean equals(Object other) {
        if (other instanceof ContentDisposition) {
            ContentDisposition contentDisposition = (ContentDisposition) other;
            if (Intrinsics.m151739e(m146865d(), contentDisposition.m146865d()) && Intrinsics.m151739e(getParameters(), contentDisposition.getParameters())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (m146865d().hashCode() * 31) + getParameters().hashCode();
    }
}
