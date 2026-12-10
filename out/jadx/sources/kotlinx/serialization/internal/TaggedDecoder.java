package kotlinx.serialization.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0001\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J+\u0010\u000b\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00072\u0006\u0010\b\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00028\u0000*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH$¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00012\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020#2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020)2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\b\u001a\u00028\u0000H\u0014¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010/\u001a\u00020\rH\u0014¢\u0006\u0004\b0\u00101J\u001f\u00103\u001a\u00020\u00032\u0006\u0010\b\u001a\u00028\u00002\u0006\u00102\u001a\u00020\rH\u0014¢\u0006\u0004\b3\u00104J3\u00108\u001a\u00028\u0001\"\n\b\u0001\u00103*\u0004\u0018\u00010\u00012\f\u00106\u001a\b\u0012\u0004\u0012\u00028\u0001052\b\u00107\u001a\u0004\u0018\u00018\u0001H\u0014¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0014H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0014¢\u0006\u0004\bB\u0010>J\r\u0010C\u001a\u00020\u0018¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u001b¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\u000e¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020 ¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020#¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020&¢\u0006\u0004\bM\u0010NJ\r\u0010O\u001a\u00020)¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020,¢\u0006\u0004\bQ\u0010RJ\u0015\u0010S\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020\r¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020W2\u0006\u0010:\u001a\u00020\rH\u0016¢\u0006\u0004\bX\u0010YJ\u001d\u0010Z\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bZ\u0010[J\u001d\u0010\\\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\\\u0010]J\u001d\u0010\u0007\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0007\u0010^J\u001d\u0010_\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b_\u0010`J\u001d\u0010a\u001a\u00020 2\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\ba\u0010bJ\u001d\u0010c\u001a\u00020#2\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bc\u0010dJ\u001d\u0010e\u001a\u00020&2\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\be\u0010fJ\u001d\u0010g\u001a\u00020)2\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bg\u0010hJ\u001d\u0010i\u001a\u00020,2\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bi\u0010jJ\u001d\u0010k\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\bk\u0010lJA\u0010m\u001a\u00028\u0001\"\n\b\u0001\u00103*\u0004\u0018\u00010\u00012\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u00106\u001a\b\u0012\u0004\u0012\u00028\u0001052\b\u00107\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\bm\u0010nJC\u0010o\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u00103*\u00020\u00012\u0006\u0010:\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u000e\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u0001052\b\u00107\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\bo\u0010nJ\u0017\u0010q\u001a\u00020W2\u0006\u0010p\u001a\u00028\u0000H\u0004¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00028\u0000H\u0004¢\u0006\u0004\bs\u0010tR*\u0010{\u001a\u0012\u0012\u0004\u0012\u00028\u00000uj\b\u0012\u0004\u0012\u00028\u0000`v8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0016\u0010|\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010\u0012R\u0014\u0010\u007f\u001a\u00020}8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bw\u0010~R\u0018\u0010\u0081\u0001\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010t¨\u0006\u0082\u0001"}, m150671d2 = {"Lkotlinx/serialization/internal/TaggedDecoder;", "", "Tag", "Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/encoding/CompositeDecoder;", "<init>", "()V", "E", "tag", "Lkotlin/Function0;", "block", "f0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "index", "b0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/Object;", "Z", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "W", "(Ljava/lang/Object;)Z", "N", "", "O", "(Ljava/lang/Object;)B", "", "X", "(Ljava/lang/Object;)S", "U", "(Ljava/lang/Object;)I", "", "V", "(Ljava/lang/Object;)J", "", "S", "(Ljava/lang/Object;)F", "", "Q", "(Ljava/lang/Object;)D", "", "P", "(Ljava/lang/Object;)C", "", "Y", "(Ljava/lang/Object;)Ljava/lang/String;", "enumDescriptor", "R", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "inlineDescriptor", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/DeserializationStrategy;", "deserializer", "previousValue", "M", "(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "descriptor", "x", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "D", "()Z", "", "g", "()Ljava/lang/Void;", "A", "H", "()B", "m", "()S", "u", "()I", "h", "()J", "y", "()F", C13832nb.f102296q, "()D", "o", "()C", CampaignEx.JSON_KEY_AD_Q, "()Ljava/lang/String;", "s", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;", "", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "C", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "B", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)B", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)S", "f", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)I", "e", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)J", "z", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)F", "F", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)D", "r", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)C", "i", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "l", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Lkotlinx/serialization/encoding/Decoder;", TtmlNode.TAG_P, "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "j", "name", "e0", "(Ljava/lang/Object;)V", "d0", "()Ljava/lang/Object;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "Ljava/util/ArrayList;", "c0", "()Ljava/util/ArrayList;", "tagStack", "flag", "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "a0", "currentTagOrNull", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@InternalSerializationApi
@SourceDebugExtension
public abstract class TaggedDecoder<Tag> implements Decoder, CompositeDecoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayList tagStack = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean flag;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Object m160280K(TaggedDecoder this$0, DeserializationStrategy deserializer, Object obj) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(deserializer, "$deserializer");
        return (deserializer.getDescriptor().mo55167b() || this$0.mo39139D()) ? this$0.m160283M(deserializer, obj) : this$0.mo39143g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final Object m160281L(TaggedDecoder this$0, DeserializationStrategy deserializer, Object obj) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(deserializer, "$deserializer");
        return this$0.m160283M(deserializer, obj);
    }

    /* JADX INFO: renamed from: f0 */
    private final Object m160282f0(Object tag, Function0 block) {
        m160300e0(tag);
        Object objInvoke = block.invoke();
        if (!this.flag) {
            m160299d0();
        }
        this.flag = false;
        return objInvoke;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: A */
    public final boolean mo159954A() {
        return mo160284N(m160299d0());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: B */
    public final byte mo159955B(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160285O(mo160180b0(descriptor, index));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: C */
    public final boolean mo159956C(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160284N(mo160180b0(descriptor, index));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: D */
    public boolean mo39139D() {
        Object objM160297a0 = m160297a0();
        if (objM160297a0 == null) {
            return false;
        }
        return mo160293W(objM160297a0);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: E */
    public final short mo159957E(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160294X(mo160180b0(descriptor, index));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: F */
    public final double mo159958F(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160287Q(mo160180b0(descriptor, index));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: G */
    public Object mo39140G(DeserializationStrategy deserializationStrategy) {
        return Decoder.DefaultImpls.m160015a(this, deserializationStrategy);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: H */
    public final byte mo159959H() {
        return mo160285O(m160299d0());
    }

    /* JADX INFO: renamed from: M */
    protected Object m160283M(DeserializationStrategy deserializer, Object previousValue) {
        Intrinsics.m151744j(deserializer, "deserializer");
        return mo39140G(deserializer);
    }

    /* JADX INFO: renamed from: N */
    protected boolean mo160284N(Object tag) {
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) objM160296Z).booleanValue();
    }

    /* JADX INFO: renamed from: O */
    protected byte mo160285O(Object tag) {
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.Byte");
        return ((Byte) objM160296Z).byteValue();
    }

    /* JADX INFO: renamed from: P */
    protected char mo160286P(Object tag) {
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.Char");
        return ((Character) objM160296Z).charValue();
    }

    /* JADX INFO: renamed from: Q */
    protected double mo160287Q(Object tag) {
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) objM160296Z).doubleValue();
    }

    /* JADX INFO: renamed from: R */
    protected int mo160288R(Object tag, SerialDescriptor enumDescriptor) {
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objM160296Z).intValue();
    }

    /* JADX INFO: renamed from: S */
    protected float mo160289S(Object tag) {
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.Float");
        return ((Float) objM160296Z).floatValue();
    }

    /* JADX INFO: renamed from: T */
    protected Decoder mo160290T(Object tag, SerialDescriptor inlineDescriptor) {
        Intrinsics.m151744j(inlineDescriptor, "inlineDescriptor");
        m160300e0(tag);
        return this;
    }

    /* JADX INFO: renamed from: U */
    protected int mo160291U(Object tag) {
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objM160296Z).intValue();
    }

    /* JADX INFO: renamed from: V */
    protected long mo160292V(Object tag) {
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) objM160296Z).longValue();
    }

    /* JADX INFO: renamed from: W */
    protected boolean mo160293W(Object tag) {
        return true;
    }

    /* JADX INFO: renamed from: X */
    protected short mo160294X(Object tag) {
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.Short");
        return ((Short) objM160296Z).shortValue();
    }

    /* JADX INFO: renamed from: Y */
    protected String mo160295Y(Object tag) {
        Object objM160296Z = m160296Z(tag);
        Intrinsics.m151742h(objM160296Z, "null cannot be cast to non-null type kotlin.String");
        return (String) objM160296Z;
    }

    /* JADX INFO: renamed from: Z */
    protected Object m160296Z(Object tag) {
        throw new SerializationException(Reflection.m151767b(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: a */
    public SerializersModule getSerializersModule() {
        return SerializersModuleBuildersKt.m160773a();
    }

    /* JADX INFO: renamed from: a0 */
    protected final Object m160297a0() {
        return CollectionsKt.m151095I0(this.tagStack);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: b */
    public CompositeDecoder mo159961b(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return this;
    }

    /* JADX INFO: renamed from: b0 */
    protected abstract Object mo160180b0(SerialDescriptor serialDescriptor, int i3);

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: c */
    public void mo159962c(SerialDescriptor descriptor) {
        Intrinsics.m151744j(descriptor, "descriptor");
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final ArrayList getTagStack() {
        return this.tagStack;
    }

    /* JADX INFO: renamed from: d0 */
    protected final Object m160299d0() {
        ArrayList arrayList = this.tagStack;
        Object objRemove = arrayList.remove(CollectionsKt.m151044p(arrayList));
        this.flag = true;
        return objRemove;
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: e */
    public final long mo159963e(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160292V(mo160180b0(descriptor, index));
    }

    /* JADX INFO: renamed from: e0 */
    protected final void m160300e0(Object name) {
        this.tagStack.add(name);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: f */
    public final int mo159964f(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160291U(mo160180b0(descriptor, index));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: g */
    public final Void mo39143g() {
        return null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: h */
    public final long mo159965h() {
        return mo160292V(m160299d0());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: i */
    public final String mo159966i(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160295Y(mo160180b0(descriptor, index));
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: j */
    public final Object mo159967j(SerialDescriptor descriptor, int index, final DeserializationStrategy deserializer, final Object previousValue) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(deserializer, "deserializer");
        return m160282f0(mo160180b0(descriptor, index), new Function0() { // from class: kotlinx.serialization.internal.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaggedDecoder.m160280K(this.f182798b, deserializer, previousValue);
            }
        });
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: k */
    public boolean mo159968k() {
        return CompositeDecoder.DefaultImpls.m160012b(this);
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: l */
    public final Decoder mo159969l(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160290T(mo160180b0(descriptor, index), descriptor.mo55169d(index));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: m */
    public final short mo159970m() {
        return mo160294X(m160299d0());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: n */
    public final double mo159971n() {
        return mo160287Q(m160299d0());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: o */
    public final char mo159972o() {
        return mo160286P(m160299d0());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: p */
    public final Object mo159973p(SerialDescriptor descriptor, int index, final DeserializationStrategy deserializer, final Object previousValue) {
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(deserializer, "deserializer");
        return m160282f0(mo160180b0(descriptor, index), new Function0() { // from class: kotlinx.serialization.internal.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TaggedDecoder.m160281L(this.f182795b, deserializer, previousValue);
            }
        });
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: q */
    public final String mo159974q() {
        return mo160295Y(m160299d0());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: r */
    public final char mo159975r(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160286P(mo160180b0(descriptor, index));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: s */
    public final int mo159976s(SerialDescriptor enumDescriptor) {
        Intrinsics.m151744j(enumDescriptor, "enumDescriptor");
        return mo160288R(m160299d0(), enumDescriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: u */
    public final int mo159977u() {
        return mo160291U(m160299d0());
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
        return mo160290T(m160299d0(), descriptor);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    /* JADX INFO: renamed from: y */
    public final float mo159980y() {
        return mo160289S(m160299d0());
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    /* JADX INFO: renamed from: z */
    public final float mo159981z(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return mo160289S(mo160180b0(descriptor, index));
    }
}
