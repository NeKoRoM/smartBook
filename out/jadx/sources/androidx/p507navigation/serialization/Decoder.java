package androidx.p507navigation.serialization;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Landroidx/navigation/serialization/Decoder;", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "", "c", "()Z", "Landroidx/navigation/serialization/ArgStore;", "Landroidx/navigation/serialization/ArgStore;", "store", "I", "elementIndex", "", "Ljava/lang/String;", "elementName", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class Decoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArgStore store;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int elementIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private String elementName;

    /* JADX INFO: renamed from: a */
    public final int m39069a(SerialDescriptor descriptor) {
        String strMo55171f;
        Intrinsics.m151744j(descriptor, "descriptor");
        int i3 = this.elementIndex;
        do {
            i3++;
            if (i3 >= descriptor.mo55170e()) {
                return -1;
            }
            strMo55171f = descriptor.mo55171f(i3);
        } while (!this.store.mo39067a(strMo55171f));
        this.elementIndex = i3;
        this.elementName = strMo55171f;
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public final Object m39070b() {
        Object objMo39068b = this.store.mo39068b(this.elementName);
        if (objMo39068b != null) {
            return objMo39068b;
        }
        throw new IllegalStateException(("Unexpected null value for non-nullable argument " + this.elementName).toString());
    }

    /* JADX INFO: renamed from: c */
    public final boolean m39071c() {
        return this.store.mo39068b(this.elementName) == null;
    }
}
