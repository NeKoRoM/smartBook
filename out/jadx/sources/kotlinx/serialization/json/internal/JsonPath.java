package kotlinx.serialization.json.internal;

import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.StructureKind;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u001e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001d¨\u0006 "}, m150671d2 = {"Lkotlinx/serialization/json/internal/JsonPath;", "", "<init>", "()V", "", "e", "Lkotlinx/serialization/descriptors/SerialDescriptor;", C12918ad.f95476o0, "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "index", "g", "(I)V", C14170v8.h.f104159W, "f", "(Ljava/lang/Object;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "()Ljava/lang/String;", "toString", "", "[Ljava/lang/Object;", "currentObjectPath", "", "[I", "indicies", "I", "currentDepth", "Tombstone", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class JsonPath {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Object[] currentObjectPath = new Object[8];

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int[] indicies;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int currentDepth;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Lkotlinx/serialization/json/internal/JsonPath$Tombstone;", "", "<init>", "()V", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private static final class Tombstone {

        /* JADX INFO: renamed from: a */
        public static final Tombstone f182955a = new Tombstone();

        private Tombstone() {
        }
    }

    public JsonPath() {
        int[] iArr = new int[8];
        for (int i3 = 0; i3 < 8; i3++) {
            iArr[i3] = -1;
        }
        this.indicies = iArr;
        this.currentDepth = -1;
    }

    /* JADX INFO: renamed from: e */
    private final void m160663e() {
        int i3 = this.currentDepth * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.currentObjectPath, i3);
        Intrinsics.m151743i(objArrCopyOf, "copyOf(...)");
        this.currentObjectPath = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.indicies, i3);
        Intrinsics.m151743i(iArrCopyOf, "copyOf(...)");
        this.indicies = iArrCopyOf;
    }

    /* JADX INFO: renamed from: a */
    public final String m160664a() {
        StringBuilder sb = new StringBuilder();
        sb.append("$");
        int i3 = this.currentDepth + 1;
        for (int i4 = 0; i4 < i3; i4++) {
            Object obj = this.currentObjectPath[i4];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                if (!Intrinsics.m151739e(serialDescriptor.getKind(), StructureKind.LIST.f182611a)) {
                    int i5 = this.indicies[i4];
                    if (i5 >= 0) {
                        sb.append(".");
                        sb.append(serialDescriptor.mo55171f(i5));
                    }
                } else if (this.indicies[i4] != -1) {
                    sb.append(C14170v8.i.f104246d);
                    sb.append(this.indicies[i4]);
                    sb.append(C14170v8.i.f104248e);
                }
            } else if (obj != Tombstone.f182955a) {
                sb.append(C14170v8.i.f104246d);
                sb.append("'");
                sb.append(obj);
                sb.append("'");
                sb.append(C14170v8.i.f104248e);
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final void m160665b() {
        int i3 = this.currentDepth;
        int[] iArr = this.indicies;
        if (iArr[i3] == -2) {
            iArr[i3] = -1;
            this.currentDepth = i3 - 1;
        }
        int i4 = this.currentDepth;
        if (i4 != -1) {
            this.currentDepth = i4 - 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m160666c(SerialDescriptor sd) {
        Intrinsics.m151744j(sd, "sd");
        int i3 = this.currentDepth + 1;
        this.currentDepth = i3;
        if (i3 == this.currentObjectPath.length) {
            m160663e();
        }
        this.currentObjectPath[i3] = sd;
    }

    /* JADX INFO: renamed from: d */
    public final void m160667d() {
        int[] iArr = this.indicies;
        int i3 = this.currentDepth;
        if (iArr[i3] == -2) {
            this.currentObjectPath[i3] = Tombstone.f182955a;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m160668f(Object key) {
        int[] iArr = this.indicies;
        int i3 = this.currentDepth;
        if (iArr[i3] != -2) {
            int i4 = i3 + 1;
            this.currentDepth = i4;
            if (i4 == this.currentObjectPath.length) {
                m160663e();
            }
        }
        Object[] objArr = this.currentObjectPath;
        int i5 = this.currentDepth;
        objArr[i5] = key;
        this.indicies[i5] = -2;
    }

    /* JADX INFO: renamed from: g */
    public final void m160669g(int index) {
        this.indicies[this.currentDepth] = index;
    }

    public String toString() {
        return m160664a();
    }
}
