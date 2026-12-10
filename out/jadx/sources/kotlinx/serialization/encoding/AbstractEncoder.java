package kotlinx.serialization.encoding;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.NoOpEncoder;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b2\u00103J%\u00104\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b4\u00105J%\u00106\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0018¢\u0006\u0004\b6\u00107J%\u00108\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u001b¢\u0006\u0004\b8\u00109J%\u0010:\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\f¢\u0006\u0004\b:\u0010;J%\u0010<\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020 ¢\u0006\u0004\b<\u0010=J%\u0010>\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020#¢\u0006\u0004\b>\u0010?J%\u0010@\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020&¢\u0006\u0004\b@\u0010AJ%\u0010B\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020)¢\u0006\u0004\bB\u0010CJ%\u0010D\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020,¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bF\u0010GJA\u0010K\u001a\u00020\t\"\n\b\u0000\u0010H*\u0004\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000I2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0004\bK\u0010LJA\u0010M\u001a\u00020\t\"\b\b\u0000\u0010H*\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\f\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000I2\b\u0010\u0012\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bM\u0010L¨\u0006N"}, m150671d2 = {"Lkotlinx/serialization/encoding/AbstractEncoder;", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "index", "", "H", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "", "value", "J", "(Ljava/lang/Object;)V", "B", "l", "(Z)V", "", "f", "(B)V", "", CampaignEx.JSON_KEY_AD_K, "(S)V", "s", "(I)V", "", "A", "(J)V", "", "m", "(F)V", "", "x", "(D)V", "", "D", "(C)V", "", "v", "(Ljava/lang/String;)V", "enumDescriptor", "g", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "h", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "o", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V", "j", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IB)V", "t", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IS)V", C13832nb.f102296q, "(Lkotlinx/serialization/descriptors/SerialDescriptor;II)V", "u", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IJ)V", "C", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlinx/serialization/descriptors/SerialDescriptor;ID)V", "i", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IC)V", TtmlNode.TAG_P, "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V", "w", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/Encoder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/SerializationStrategy;", "serializer", "F", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "y", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@ExperimentalSerializationApi
public abstract class AbstractEncoder implements Encoder, CompositeEncoder {
    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: A */
    public void mo159982A(long value) {
        mo39148J(Long.valueOf(value));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: B */
    public void mo39146B() {
        throw new SerializationException("'null' is not supported by default");
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: C */
    public final void mo159983C(SerialDescriptor descriptor, int index, float value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (mo39147H(descriptor, index)) {
            mo159998m(value);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: D */
    public void mo159984D(char value) {
        mo39148J(Character.valueOf(value));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: E */
    public void mo159985E() {
        Encoder.DefaultImpls.m160017b(this);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: F */
    public void mo159986F(SerialDescriptor descriptor, int index, SerializationStrategy serializer, Object value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(serializer, "serializer");
        if (mo39147H(descriptor, index)) {
            mo39151e(serializer, value);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: G */
    public final void mo159987G(SerialDescriptor descriptor, int index, double value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (mo39147H(descriptor, index)) {
            mo160008x(value);
        }
    }

    /* JADX INFO: renamed from: H */
    public boolean mo39147H(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return true;
    }

    /* JADX INFO: renamed from: I */
    public void m159988I(SerializationStrategy serializationStrategy, Object obj) {
        Encoder.DefaultImpls.m160018c(this, serializationStrategy, obj);
    }

    /* JADX INFO: renamed from: J */
    public void mo39148J(Object value) {
        Intrinsics.m151744j(value, "value");
        throw new SerializationException("Non-serializable " + Reflection.m151767b(value.getClass()) + " is not supported by " + Reflection.m151767b(getClass()) + " encoder");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: b */
    public CompositeEncoder mo159989b(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: c */
    public void mo159990c(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: e */
    public void mo39151e(SerializationStrategy serializationStrategy, Object obj) {
        Encoder.DefaultImpls.m160019d(this, serializationStrategy, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: f */
    public void mo159991f(byte value) {
        mo39148J(Byte.valueOf(value));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: g */
    public void mo159992g(SerialDescriptor enumDescriptor, int index) {
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        mo39148J(Integer.valueOf(index));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: h */
    public Encoder mo159993h(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: i */
    public final void mo159994i(SerialDescriptor descriptor, int index, char value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (mo39147H(descriptor, index)) {
            mo159984D(value);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: j */
    public final void mo159995j(SerialDescriptor descriptor, int index, byte value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (mo39147H(descriptor, index)) {
            mo159991f(value);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: k */
    public void mo159996k(short value) {
        mo39148J(Short.valueOf(value));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: l */
    public void mo159997l(boolean value) {
        mo39148J(Boolean.valueOf(value));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: m */
    public void mo159998m(float value) {
        mo39148J(Float.valueOf(value));
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: n */
    public final void mo159999n(SerialDescriptor descriptor, int index, int value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (mo39147H(descriptor, index)) {
            mo160003s(value);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: o */
    public final void mo160000o(SerialDescriptor descriptor, int index, boolean value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (mo39147H(descriptor, index)) {
            mo159997l(value);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: p */
    public final void mo160001p(SerialDescriptor descriptor, int index, String value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(value, "value");
        if (mo39147H(descriptor, index)) {
            mo160006v(value);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: q */
    public boolean mo160002q(SerialDescriptor serialDescriptor, int i3) {
        return CompositeEncoder.DefaultImpls.m160014a(this, serialDescriptor, i3);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: s */
    public void mo160003s(int value) {
        mo39148J(Integer.valueOf(value));
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: t */
    public final void mo160004t(SerialDescriptor descriptor, int index, short value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (mo39147H(descriptor, index)) {
            mo159996k(value);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: u */
    public final void mo160005u(SerialDescriptor descriptor, int index, long value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (mo39147H(descriptor, index)) {
            mo159982A(value);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: v */
    public void mo160006v(String value) {
        Intrinsics.m151744j(value, "value");
        mo39148J(value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: w */
    public final Encoder mo160007w(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo39147H(descriptor, index) ? mo159993h(descriptor.mo55169d(index)) : NoOpEncoder.f182704a;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: x */
    public void mo160008x(double value) {
        mo39148J(Double.valueOf(value));
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: y */
    public void mo160009y(SerialDescriptor descriptor, int index, SerializationStrategy serializer, Object value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(serializer, "serializer");
        if (mo39147H(descriptor, index)) {
            m159988I(serializer, value);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: z */
    public CompositeEncoder mo160010z(SerialDescriptor serialDescriptor, int i3) {
        return Encoder.DefaultImpls.m160016a(this, serialDescriptor, i3);
    }
}
