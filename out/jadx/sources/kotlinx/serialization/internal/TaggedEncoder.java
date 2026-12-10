package kotlinx.serialization.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00028\u0000*\u00020\u00072\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0001H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u001dH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020 H\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020#H\u0014¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u000bH\u0014¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020+H\u0014¢\u0006\u0004\b,\u0010-J\u001f\u0010/\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020.H\u0014¢\u0006\u0004\b/\u00100J'\u00103\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u00101\u001a\u00020\u00072\u0006\u00102\u001a\u00020\tH\u0014¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u00105\u001a\u00020\u0007H\u0014¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\u0012H\u0016¢\u0006\u0004\b<\u0010\u0006J\u0015\u0010=\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u001d¢\u0006\u0004\bA\u0010BJ\u0015\u0010C\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020 ¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020#¢\u0006\u0004\bG\u0010HJ\u0015\u0010I\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020&¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020+¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020.¢\u0006\u0004\bM\u0010NJ\u001d\u0010O\u001a\u00020\u00122\u0006\u00101\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0007¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u0007H\u0014¢\u0006\u0004\bU\u0010TJ%\u0010V\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u000b¢\u0006\u0004\bV\u0010WJ%\u0010X\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001a¢\u0006\u0004\bX\u0010YJ%\u0010Z\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u001d¢\u0006\u0004\bZ\u0010[J%\u0010\\\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\\\u0010]J%\u0010^\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020 ¢\u0006\u0004\b^\u0010_J%\u0010`\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020#¢\u0006\u0004\b`\u0010aJ%\u0010b\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020&¢\u0006\u0004\bb\u0010cJ%\u0010d\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020+¢\u0006\u0004\bd\u0010eJ%\u0010f\u001a\u00020\u00122\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020.¢\u0006\u0004\bf\u0010gJ\u001d\u0010h\u001a\u00020\u00032\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bh\u0010iJA\u0010l\u001a\u00020\u0012\"\n\b\u0001\u0010\u0017*\u0004\u0018\u00010\u00012\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010j2\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\bl\u0010mJA\u0010n\u001a\u00020\u0012\"\b\b\u0001\u0010\u0017*\u00020\u00012\u0006\u00108\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010k\u001a\b\u0012\u0004\u0012\u00028\u00010j2\b\u0010\u0011\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\bn\u0010mJ\u0017\u0010p\u001a\u00020\u00122\u0006\u0010o\u001a\u00028\u0000H\u0004¢\u0006\u0004\bp\u0010\u0016J\u000f\u0010q\u001a\u00028\u0000H\u0004¢\u0006\u0004\bq\u0010rR\u001a\u0010v\u001a\b\u0012\u0004\u0012\u00028\u00000s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010y\u001a\u00020w8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bt\u0010xR\u0014\u0010{\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bz\u0010rR\u0016\u0010}\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b|\u0010r¨\u0006~"}, m150671d2 = {"Lkotlinx/serialization/internal/TaggedEncoder;", "", "Tag", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", CampaignEx.JSON_KEY_DESC, "", "index", "", "H", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "a0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/Object;", "tag", "value", "", "W", "(Ljava/lang/Object;Ljava/lang/Object;)V", "S", "(Ljava/lang/Object;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Q", "(Ljava/lang/Object;I)V", "", "K", "(Ljava/lang/Object;B)V", "", "U", "(Ljava/lang/Object;S)V", "", "R", "(Ljava/lang/Object;J)V", "", "O", "(Ljava/lang/Object;F)V", "", "M", "(Ljava/lang/Object;D)V", "J", "(Ljava/lang/Object;Z)V", "", "L", "(Ljava/lang/Object;C)V", "", "V", "(Ljava/lang/Object;Ljava/lang/String;)V", "enumDescriptor", MediationMetaData.KEY_ORDINAL, "N", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "inlineDescriptor", "P", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "descriptor", "h", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "E", "B", "l", "(Z)V", "f", "(B)V", CampaignEx.JSON_KEY_AD_K, "(S)V", "s", "(I)V", "A", "(J)V", "m", "(F)V", "x", "(D)V", "D", "(C)V", "v", "(Ljava/lang/String;)V", "g", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeEncoder;", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "X", "o", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IZ)V", "j", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IB)V", "t", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IS)V", C13832nb.f102296q, "(Lkotlinx/serialization/descriptors/SerialDescriptor;II)V", "u", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IJ)V", "C", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IF)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlinx/serialization/descriptors/SerialDescriptor;ID)V", "i", "(Lkotlinx/serialization/descriptors/SerialDescriptor;IC)V", TtmlNode.TAG_P, "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILjava/lang/String;)V", "w", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/SerializationStrategy;", "serializer", "F", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "y", "name", "c0", "b0", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "a", "Ljava/util/ArrayList;", "tagStack", "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "Y", "currentTag", "Z", "currentTagOrNull", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@InternalSerializationApi
@SourceDebugExtension
public abstract class TaggedEncoder<Tag> implements Encoder, CompositeEncoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayList tagStack = new ArrayList();

    /* JADX INFO: renamed from: H */
    private final boolean m160301H(SerialDescriptor desc, int index) {
        m160321c0(mo160186a0(desc, index));
        return true;
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: A */
    public final void mo159982A(long value) {
        mo160311R(m160320b0(), value);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: B */
    public void mo39146B() {
        mo160313T(m160320b0());
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: C */
    public final void mo159983C(SerialDescriptor descriptor, int index, float value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        mo160308O(mo160186a0(descriptor, index), value);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: D */
    public final void mo159984D(char value) {
        mo160305L(m160320b0(), value);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: E */
    public void mo159985E() {
        m160312S(m160318Y());
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: F */
    public void mo159986F(SerialDescriptor descriptor, int index, SerializationStrategy serializer, Object value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(serializer, "serializer");
        if (m160301H(descriptor, index)) {
            mo39151e(serializer, value);
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: G */
    public final void mo159987G(SerialDescriptor descriptor, int index, double value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        mo160306M(mo160186a0(descriptor, index), value);
    }

    /* JADX INFO: renamed from: I */
    public void m160302I(SerializationStrategy serializationStrategy, Object obj) {
        Encoder.DefaultImpls.m160018c(this, serializationStrategy, obj);
    }

    /* JADX INFO: renamed from: J */
    protected void mo160303J(Object tag, boolean value) {
        mo160316W(tag, Boolean.valueOf(value));
    }

    /* JADX INFO: renamed from: K */
    protected void mo160304K(Object tag, byte value) {
        mo160316W(tag, Byte.valueOf(value));
    }

    /* JADX INFO: renamed from: L */
    protected void mo160305L(Object tag, char value) {
        mo160316W(tag, Character.valueOf(value));
    }

    /* JADX INFO: renamed from: M */
    protected void mo160306M(Object tag, double value) {
        mo160316W(tag, Double.valueOf(value));
    }

    /* JADX INFO: renamed from: N */
    protected void mo160307N(Object tag, SerialDescriptor enumDescriptor, int ordinal) {
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        mo160316W(tag, Integer.valueOf(ordinal));
    }

    /* JADX INFO: renamed from: O */
    protected void mo160308O(Object tag, float value) {
        mo160316W(tag, Float.valueOf(value));
    }

    /* JADX INFO: renamed from: P */
    protected Encoder mo160309P(Object tag, SerialDescriptor inlineDescriptor) {
        Intrinsics.m151744j(inlineDescriptor, "inlineDescriptor");
        m160321c0(tag);
        return this;
    }

    /* JADX INFO: renamed from: Q */
    protected void mo160310Q(Object tag, int value) {
        mo160316W(tag, Integer.valueOf(value));
    }

    /* JADX INFO: renamed from: R */
    protected void mo160311R(Object tag, long value) {
        mo160316W(tag, Long.valueOf(value));
    }

    /* JADX INFO: renamed from: S */
    protected void m160312S(Object tag) {
    }

    /* JADX INFO: renamed from: T */
    protected void mo160313T(Object tag) {
        throw new SerializationException("null is not supported");
    }

    /* JADX INFO: renamed from: U */
    protected void mo160314U(Object tag, short value) {
        mo160316W(tag, Short.valueOf(value));
    }

    /* JADX INFO: renamed from: V */
    protected void mo160315V(Object tag, String value) {
        Intrinsics.m151744j(value, "value");
        mo160316W(tag, value);
    }

    /* JADX INFO: renamed from: W */
    protected void mo160316W(Object tag, Object value) {
        Intrinsics.m151744j(value, "value");
        throw new SerializationException("Non-serializable " + Reflection.m151767b(value.getClass()) + " is not supported by " + Reflection.m151767b(getClass()) + " encoder");
    }

    /* JADX INFO: renamed from: X */
    protected void mo160317X(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
    }

    /* JADX INFO: renamed from: Y */
    protected final Object m160318Y() {
        return CollectionsKt.m151093G0(this.tagStack);
    }

    /* JADX INFO: renamed from: Z */
    protected final Object m160319Z() {
        return CollectionsKt.m151095I0(this.tagStack);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: a */
    public SerializersModule mo39150a() {
        return SerializersModuleBuildersKt.m160773a();
    }

    /* JADX INFO: renamed from: a0 */
    protected abstract Object mo160186a0(SerialDescriptor serialDescriptor, int i3);

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: b */
    public CompositeEncoder mo159989b(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    protected final Object m160320b0() {
        if (this.tagStack.isEmpty()) {
            throw new SerializationException("No tag in stack for requested element");
        }
        ArrayList arrayList = this.tagStack;
        return arrayList.remove(CollectionsKt.m151044p(arrayList));
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: c */
    public final void mo159990c(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        if (!this.tagStack.isEmpty()) {
            m160320b0();
        }
        mo160317X(descriptor);
    }

    /* JADX INFO: renamed from: c0 */
    protected final void m160321c0(Object name) {
        this.tagStack.add(name);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: e */
    public void mo39151e(SerializationStrategy serializationStrategy, Object obj) {
        Encoder.DefaultImpls.m160019d(this, serializationStrategy, obj);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: f */
    public final void mo159991f(byte value) {
        mo160304K(m160320b0(), value);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: g */
    public final void mo159992g(SerialDescriptor enumDescriptor, int index) {
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        mo160307N(m160320b0(), enumDescriptor, index);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: h */
    public Encoder mo159993h(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160309P(m160320b0(), descriptor);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: i */
    public final void mo159994i(SerialDescriptor descriptor, int index, char value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        mo160305L(mo160186a0(descriptor, index), value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: j */
    public final void mo159995j(SerialDescriptor descriptor, int index, byte value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        mo160304K(mo160186a0(descriptor, index), value);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: k */
    public final void mo159996k(short value) {
        mo160314U(m160320b0(), value);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: l */
    public final void mo159997l(boolean value) {
        mo160303J(m160320b0(), value);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: m */
    public final void mo159998m(float value) {
        mo160308O(m160320b0(), value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: n */
    public final void mo159999n(SerialDescriptor descriptor, int index, int value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        mo160310Q(mo160186a0(descriptor, index), value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: o */
    public final void mo160000o(SerialDescriptor descriptor, int index, boolean value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        mo160303J(mo160186a0(descriptor, index), value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: p */
    public final void mo160001p(SerialDescriptor descriptor, int index, String value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(value, "value");
        mo160315V(mo160186a0(descriptor, index), value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: q */
    public boolean mo160002q(SerialDescriptor serialDescriptor, int i3) {
        return CompositeEncoder.DefaultImpls.m160014a(this, serialDescriptor, i3);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: s */
    public final void mo160003s(int value) {
        mo160310Q(m160320b0(), value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: t */
    public final void mo160004t(SerialDescriptor descriptor, int index, short value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        mo160314U(mo160186a0(descriptor, index), value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: u */
    public final void mo160005u(SerialDescriptor descriptor, int index, long value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        mo160311R(mo160186a0(descriptor, index), value);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: v */
    public final void mo160006v(String value) {
        Intrinsics.m151744j(value, "value");
        mo160315V(m160320b0(), value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: w */
    public final Encoder mo160007w(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160309P(mo160186a0(descriptor, index), descriptor.mo55169d(index));
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: x */
    public final void mo160008x(double value) {
        mo160306M(m160320b0(), value);
    }

    @Override // kotlinx.serialization.encoding.CompositeEncoder
    /* JADX INFO: renamed from: y */
    public void mo160009y(SerialDescriptor descriptor, int index, SerializationStrategy serializer, Object value) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(serializer, "serializer");
        if (m160301H(descriptor, index)) {
            m160302I(serializer, value);
        }
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: z */
    public CompositeEncoder mo160010z(SerialDescriptor serialDescriptor, int i3) {
        return Encoder.DefaultImpls.m160016a(this, serialDescriptor, i3);
    }
}
