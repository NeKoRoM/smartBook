package io.ktor.http.content;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.ContentDisposition;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u001a\u001b\u001c\u001dB\u001f\b\u0004\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\t\u0010\u0013R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00158FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\u0018\u0082\u0001\u0004\u001e\u001f !¨\u0006\""}, m150671d2 = {"Lio/ktor/http/content/PartData;", "", "Lkotlin/Function0;", "", "dispose", "Lio/ktor/http/Headers;", "headers", "<init>", "(Lkotlin/jvm/functions/Function0;Lio/ktor/http/Headers;)V", "a", "Lkotlin/jvm/functions/Function0;", "getDispose", "()Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/http/Headers;", "()Lio/ktor/http/Headers;", "Lio/ktor/http/ContentDisposition;", "c", "Lkotlin/Lazy;", "()Lio/ktor/http/ContentDisposition;", "contentDisposition", "Lio/ktor/http/ContentType;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getContentType", "()Lio/ktor/http/ContentType;", "contentType", "BinaryChannelItem", "BinaryItem", "FileItem", "FormItem", "Lio/ktor/http/content/PartData$BinaryChannelItem;", "Lio/ktor/http/content/PartData$BinaryItem;", "Lio/ktor/http/content/PartData$FileItem;", "Lio/ktor/http/content/PartData$FormItem;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class PartData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 dispose;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Headers headers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy contentDisposition;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy contentType;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lio/ktor/http/content/PartData$BinaryChannelItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class BinaryChannelItem extends PartData {

        /* JADX INFO: renamed from: io.ktor.http.content.PartData$BinaryChannelItem$1 */
        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m150671d2 = {"<anonymous>", "", "invoke"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        final class C247271 extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: g */
            public static final C247271 f168332g = new C247271();

            C247271() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168595invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168595invoke() {
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"Lio/ktor/http/content/PartData$BinaryItem;", "Lio/ktor/http/content/PartData;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class BinaryItem extends PartData {
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/http/content/PartData$FileItem;", "Lio/ktor/http/content/PartData;", "Lkotlin/Function0;", "Lio/ktor/utils/io/core/Input;", IronSourceConstants.EVENTS_PROVIDER, "", "dispose", "Lio/ktor/http/Headers;", "partHeaders", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lio/ktor/http/Headers;)V", "e", "Lkotlin/jvm/functions/Function0;", "c", "()Lkotlin/jvm/functions/Function0;", "", "f", "Ljava/lang/String;", "getOriginalFileName", "()Ljava/lang/String;", "originalFileName", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class FileItem extends PartData {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final Function0 provider;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final String originalFileName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FileItem(Function0 provider, Function0 dispose, Headers partHeaders) {
            super(dispose, partHeaders, 0 == true ? 1 : 0);
            Intrinsics.m151744j(provider, "provider");
            Intrinsics.m151744j(dispose, "dispose");
            Intrinsics.m151744j(partHeaders, "partHeaders");
            this.provider = provider;
            ContentDisposition contentDispositionM147485a = m147485a();
            this.originalFileName = contentDispositionM147485a != null ? contentDispositionM147485a.m146966c("filename") : null;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Function0 getProvider() {
            return this.provider;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m150671d2 = {"Lio/ktor/http/content/PartData$FormItem;", "Lio/ktor/http/content/PartData;", "", "value", "Lkotlin/Function0;", "", "dispose", "Lio/ktor/http/Headers;", "partHeaders", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lio/ktor/http/Headers;)V", "e", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "ktor-http"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class FormItem extends PartData {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FormItem(String value, Function0 dispose, Headers partHeaders) {
            super(dispose, partHeaders, null);
            Intrinsics.m151744j(value, "value");
            Intrinsics.m151744j(dispose, "dispose");
            Intrinsics.m151744j(partHeaders, "partHeaders");
            this.value = value;
        }
    }

    private PartData(Function0 function0, Headers headers) {
        this.dispose = function0;
        this.headers = headers;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.contentDisposition = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<ContentDisposition>() { // from class: io.ktor.http.content.PartData$contentDisposition$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ContentDisposition invoke() {
                String str = this.f168336g.getHeaders().get(HttpHeaders.f167841a.m147007h());
                if (str != null) {
                    return ContentDisposition.INSTANCE.m146866a(str);
                }
                return null;
            }
        });
        this.contentType = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<ContentType>() { // from class: io.ktor.http.content.PartData$contentType$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ContentType invoke() {
                String str = this.f168337g.getHeaders().get(HttpHeaders.f167841a.m147010k());
                if (str != null) {
                    return ContentType.INSTANCE.m146874b(str);
                }
                return null;
            }
        });
    }

    public /* synthetic */ PartData(Function0 function0, Headers headers, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, headers);
    }

    /* JADX INFO: renamed from: a */
    public final ContentDisposition m147485a() {
        return (ContentDisposition) this.contentDisposition.getValue();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Headers getHeaders() {
        return this.headers;
    }
}
