package kotlinx.serialization.encoding;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0019H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001cH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u001f\u0010%\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0013H&¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\"H&¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020\"H&¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020*2\u0006\u0010'\u001a\u00020\"2\u0006\u0010-\u001a\u00020\u0013H\u0016¢\u0006\u0004\b.\u0010/J1\u00103\u001a\u00020\u0002\"\n\b\u0000\u00100*\u0004\u0018\u00010\u00012\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u0000012\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b3\u00104R\u0014\u00108\u001a\u0002058&X¦\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, m150671d2 = {"Lkotlinx/serialization/encoding/Encoder;", "", "", "E", "()V", "B", "", "value", "l", "(Z)V", "", "f", "(B)V", "", CampaignEx.JSON_KEY_AD_K, "(S)V", "", "D", "(C)V", "", "s", "(I)V", "", "A", "(J)V", "", "m", "(F)V", "", "x", "(D)V", "", "v", "(Ljava/lang/String;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "enumDescriptor", "index", "g", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "descriptor", "h", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "collectionSize", "z", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/CompositeEncoder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/SerializationStrategy;", "serializer", "e", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "Lkotlinx/serialization/modules/SerializersModule;", "a", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface Encoder {

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static CompositeEncoder m160016a(Encoder encoder, SerialDescriptor descriptor, int i3) {
            Intrinsics.m151744j(descriptor, "descriptor");
            return encoder.mo159989b(descriptor);
        }

        /* JADX INFO: renamed from: b */
        public static void m160017b(Encoder encoder) {
        }

        /* JADX INFO: renamed from: c */
        public static void m160018c(Encoder encoder, SerializationStrategy serializer, Object obj) {
            Intrinsics.m151744j(serializer, "serializer");
            if (serializer.getDescriptor().mo55167b()) {
                encoder.mo39151e(serializer, obj);
            } else if (obj == null) {
                encoder.mo39146B();
            } else {
                encoder.mo159985E();
                encoder.mo39151e(serializer, obj);
            }
        }

        /* JADX INFO: renamed from: d */
        public static void m160019d(Encoder encoder, SerializationStrategy serializer, Object obj) {
            Intrinsics.m151744j(serializer, "serializer");
            serializer.serialize(encoder, obj);
        }
    }

    /* JADX INFO: renamed from: A */
    void mo159982A(long value);

    /* JADX INFO: renamed from: B */
    void mo39146B();

    /* JADX INFO: renamed from: D */
    void mo159984D(char value);

    /* JADX INFO: renamed from: E */
    void mo159985E();

    /* JADX INFO: renamed from: a */
    SerializersModule mo39150a();

    /* JADX INFO: renamed from: b */
    CompositeEncoder mo159989b(SerialDescriptor descriptor);

    /* JADX INFO: renamed from: e */
    void mo39151e(SerializationStrategy serializer, Object value);

    /* JADX INFO: renamed from: f */
    void mo159991f(byte value);

    /* JADX INFO: renamed from: g */
    void mo159992g(SerialDescriptor enumDescriptor, int index);

    /* JADX INFO: renamed from: h */
    Encoder mo159993h(SerialDescriptor descriptor);

    /* JADX INFO: renamed from: k */
    void mo159996k(short value);

    /* JADX INFO: renamed from: l */
    void mo159997l(boolean value);

    /* JADX INFO: renamed from: m */
    void mo159998m(float value);

    /* JADX INFO: renamed from: s */
    void mo160003s(int value);

    /* JADX INFO: renamed from: v */
    void mo160006v(String value);

    /* JADX INFO: renamed from: x */
    void mo160008x(double value);

    /* JADX INFO: renamed from: z */
    CompositeEncoder mo160010z(SerialDescriptor descriptor, int collectionSize);
}
