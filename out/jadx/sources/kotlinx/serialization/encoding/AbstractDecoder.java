package kotlinx.serialization.encoding;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u001b\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b,\u0010-J5\u00102\u001a\u00028\u0000\"\n\b\u0000\u0010.*\u0004\u0018\u00010\u00052\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\n\b\u0002\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00022\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u0002062\u0006\u0010+\u001a\u00020'H\u0016¢\u0006\u0004\b7\u00108J\u001d\u0010:\u001a\u00020\b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u00122\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\u00020\u00152\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\b@\u0010AJ\u001d\u0010B\u001a\u00020\u00182\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bB\u0010CJ\u001d\u0010D\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bF\u0010GJ\u001d\u0010H\u001a\u00020!2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bH\u0010IJ\u001d\u0010J\u001a\u00020$2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\u00012\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u0015H\u0016¢\u0006\u0004\bL\u0010MJ=\u0010N\u001a\u00028\u0000\"\u0004\b\u0000\u0010.2\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\f\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\bN\u0010OJC\u0010P\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010.*\u00020\u00052\u0006\u0010+\u001a\u00020'2\u0006\u00109\u001a\u00020\u00152\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000/2\b\u00101\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\bP\u0010O¨\u0006Q"}, m150671d2 = {"Lkotlinx/serialization/encoding/AbstractDecoder;", "Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/encoding/CompositeDecoder;", "<init>", "()V", "", "J", "()Ljava/lang/Object;", "", "D", "()Z", "", "g", "()Ljava/lang/Void;", "A", "", "H", "()B", "", "m", "()S", "", "u", "()I", "", "h", "()J", "", "y", "()F", "", C13832nb.f102296q, "()D", "", "o", "()C", "", CampaignEx.JSON_KEY_AD_Q, "()Ljava/lang/String;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "enumDescriptor", "s", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "descriptor", "x", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/DeserializationStrategy;", "deserializer", "previousValue", "I", "(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "index", "C", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "B", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)B", "E", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)S", "f", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)I", "e", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)J", "z", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F", "F", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)D", "r", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)C", "i", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "l", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/Decoder;", TtmlNode.TAG_P, "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "j", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@ExperimentalSerializationApi
@SourceDebugExtension
public abstract class AbstractDecoder implements Decoder, CompositeDecoder {
    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: A */
    public boolean mo159954A() {
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objMo39141J).booleanValue();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: B */
    public final byte mo159955B(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159959H();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: C */
    public final boolean mo159956C(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159954A();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: D */
    public boolean mo39139D() {
        return true;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: E */
    public final short mo159957E(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159970m();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: F */
    public final double mo159958F(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159971n();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: G */
    public Object mo39140G(DeserializationStrategy deserializationStrategy) {
        return Decoder.DefaultImpls.m160015a(this, deserializationStrategy);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: H */
    public byte mo159959H() {
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) objMo39141J).byteValue();
    }

    /* JADX INFO: renamed from: I */
    public Object m159960I(DeserializationStrategy deserializer, Object previousValue) {
        Intrinsics.m151744j(deserializer, "deserializer");
        return mo39140G(deserializer);
    }

    /* JADX INFO: renamed from: J */
    public Object mo39141J() {
        throw new SerializationException(Reflection.m151767b(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: b */
    public CompositeDecoder mo159961b(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: c */
    public void mo159962c(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: e */
    public final long mo159963e(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159965h();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: f */
    public final int mo159964f(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159977u();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: g */
    public Void mo39143g() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: h */
    public long mo159965h() {
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objMo39141J).longValue();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: i */
    public final String mo159966i(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159974q();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: j */
    public final Object mo159967j(SerialDescriptor descriptor, int index, DeserializationStrategy deserializer, Object previousValue) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(deserializer, "deserializer");
        return (deserializer.getDescriptor().mo55167b() || mo39139D()) ? m159960I(deserializer, previousValue) : mo39143g();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: k */
    public boolean mo159968k() {
        return CompositeDecoder.DefaultImpls.m160012b(this);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: l */
    public Decoder mo159969l(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159979x(descriptor.mo55169d(index));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: m */
    public short mo159970m() {
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) objMo39141J).shortValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: n */
    public double mo159971n() {
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objMo39141J).doubleValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: o */
    public char mo159972o() {
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objMo39141J).charValue();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: p */
    public Object mo159973p(SerialDescriptor descriptor, int index, DeserializationStrategy deserializer, Object previousValue) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(deserializer, "deserializer");
        return m159960I(deserializer, previousValue);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: q */
    public String mo159974q() {
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.String");
        return (String) objMo39141J;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: r */
    public final char mo159975r(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159972o();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: s */
    public int mo159976s(SerialDescriptor enumDescriptor) {
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objMo39141J).intValue();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: u */
    public int mo159977u() {
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objMo39141J).intValue();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: v */
    public int mo159978v(SerialDescriptor serialDescriptor) {
        return CompositeDecoder.DefaultImpls.m160011a(this, serialDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: x */
    public Decoder mo159979x(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return this;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: y */
    public float mo159980y() {
        Object objMo39141J = mo39141J();
        Intrinsics.m151742h(objMo39141J, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objMo39141J).floatValue();
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: z */
    public final float mo159981z(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo159980y();
    }
}
