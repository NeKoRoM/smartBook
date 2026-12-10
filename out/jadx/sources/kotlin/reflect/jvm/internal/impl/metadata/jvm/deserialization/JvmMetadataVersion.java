package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

/* JADX INFO: loaded from: classes13.dex */
public final class JvmMetadataVersion extends BinaryVersion {

    /* JADX INFO: renamed from: h */
    public static final Companion f178729h = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final JvmMetadataVersion f178730i;

    /* JADX INFO: renamed from: j */
    public static final JvmMetadataVersion f178731j;

    /* JADX INFO: renamed from: k */
    public static final JvmMetadataVersion f178732k;

    /* JADX INFO: renamed from: g */
    private final boolean f178733g;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        JvmMetadataVersion jvmMetadataVersion = new JvmMetadataVersion(1, 8, 0);
        f178730i = jvmMetadataVersion;
        f178731j = jvmMetadataVersion.m155600m();
        f178732k = new JvmMetadataVersion(new int[0]);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(int... numbers) {
        this(numbers, false);
        Intrinsics.m151744j(numbers, "numbers");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JvmMetadataVersion(int[] versionArray, boolean z2) {
        super(Arrays.copyOf(versionArray, versionArray.length));
        Intrinsics.m151744j(versionArray, "versionArray");
        this.f178733g = z2;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m155595i(JvmMetadataVersion jvmMetadataVersion) {
        if ((m155371a() == 1 && m155372b() == 0) || m155371a() == 0) {
            return false;
        }
        return !m155596l(jvmMetadataVersion);
    }

    /* JADX INFO: renamed from: l */
    private final boolean m155596l(JvmMetadataVersion jvmMetadataVersion) {
        if (m155371a() > jvmMetadataVersion.m155371a()) {
            return true;
        }
        return m155371a() >= jvmMetadataVersion.m155371a() && m155372b() > jvmMetadataVersion.m155372b();
    }

    /* JADX INFO: renamed from: h */
    public final boolean m155597h(JvmMetadataVersion metadataVersionFromLanguageVersion) {
        Intrinsics.m151744j(metadataVersionFromLanguageVersion, "metadataVersionFromLanguageVersion");
        if (m155371a() == 2 && m155372b() == 0) {
            JvmMetadataVersion jvmMetadataVersion = f178730i;
            if (jvmMetadataVersion.m155371a() == 1 && jvmMetadataVersion.m155372b() == 8) {
                return true;
            }
        }
        return m155595i(metadataVersionFromLanguageVersion.m155599k(this.f178733g));
    }

    /* JADX INFO: renamed from: j */
    public final boolean m155598j() {
        return this.f178733g;
    }

    /* JADX INFO: renamed from: k */
    public final JvmMetadataVersion m155599k(boolean z2) {
        JvmMetadataVersion jvmMetadataVersion = z2 ? f178730i : f178731j;
        return jvmMetadataVersion.m155596l(this) ? jvmMetadataVersion : this;
    }

    /* JADX INFO: renamed from: m */
    public final JvmMetadataVersion m155600m() {
        return (m155371a() == 1 && m155372b() == 9) ? new JvmMetadataVersion(2, 0, 0) : new JvmMetadataVersion(m155371a(), m155372b() + 1, 0);
    }
}
