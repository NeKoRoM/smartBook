package kotlinx.serialization.internal;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B%\b\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00028\u00022\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001H$¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00028\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0018\u0010\t\u001a\u00028\u0000*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u001bR\u0018\u0010\n\u001a\u00028\u0001*\u00028\u00028$X¤\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001b\u0082\u0001\u0002\u001d\u001e¨\u0006\u001f"}, m150671d2 = {"Lkotlinx/serialization/internal/KeyValueSerializer;", "K", "V", "R", "Lkotlinx/serialization/KSerializer;", "keySerializer", "valueSerializer", "<init>", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V", C14170v8.h.f104159W, "value", "e", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "a", "Lkotlinx/serialization/KSerializer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlinx/serialization/KSerializer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Ljava/lang/Object;", "c", "Lkotlinx/serialization/internal/MapEntrySerializer;", "Lkotlinx/serialization/internal/PairSerializer;", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@PublishedApi
@SourceDebugExtension
public abstract class KeyValueSerializer<K, V, R> implements KSerializer<R> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final KSerializer keySerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final KSerializer valueSerializer;

    private KeyValueSerializer(KSerializer kSerializer, KSerializer kSerializer2) {
        this.keySerializer = kSerializer;
        this.valueSerializer = kSerializer2;
    }

    public /* synthetic */ KeyValueSerializer(KSerializer kSerializer, KSerializer kSerializer2, DefaultConstructorMarker defaultConstructorMarker) {
        this(kSerializer, kSerializer2);
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo160143a(Object obj);

    /* JADX INFO: renamed from: b, reason: from getter */
    protected final KSerializer getKeySerializer() {
        return this.keySerializer;
    }

    /* JADX INFO: renamed from: c */
    protected abstract Object mo160145c(Object obj);

    /* JADX INFO: renamed from: d, reason: from getter */
    protected final KSerializer getValueSerializer() {
        return this.valueSerializer;
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public Object deserialize(Decoder decoder) {
        Object objMo160147e;
        Intrinsics.m151744j(decoder, "decoder");
        SerialDescriptor descriptor = getDescriptor();
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(descriptor);
        if (compositeDecoderMo159961b.mo159968k()) {
            objMo160147e = mo160147e(CompositeDecoder.DefaultImpls.m160013c(compositeDecoderMo159961b, getDescriptor(), 0, getKeySerializer(), null, 8, null), CompositeDecoder.DefaultImpls.m160013c(compositeDecoderMo159961b, getDescriptor(), 1, getValueSerializer(), null, 8, null));
        } else {
            Object objM160013c = TuplesKt.f182756a;
            Object objM160013c2 = TuplesKt.f182756a;
            while (true) {
                int iMo39144w = compositeDecoderMo159961b.mo39144w(getDescriptor());
                if (iMo39144w == -1) {
                    if (objM160013c == TuplesKt.f182756a) {
                        throw new SerializationException("Element 'key' is missing");
                    }
                    if (objM160013c2 == TuplesKt.f182756a) {
                        throw new SerializationException("Element 'value' is missing");
                    }
                    objMo160147e = mo160147e(objM160013c, objM160013c2);
                    break;
                }
                if (iMo39144w == 0) {
                    objM160013c = CompositeDecoder.DefaultImpls.m160013c(compositeDecoderMo159961b, getDescriptor(), 0, getKeySerializer(), null, 8, null);
                } else {
                    if (iMo39144w != 1) {
                        throw new SerializationException("Invalid index: " + iMo39144w);
                    }
                    objM160013c2 = CompositeDecoder.DefaultImpls.m160013c(compositeDecoderMo159961b, getDescriptor(), 1, getValueSerializer(), null, 8, null);
                }
            }
        }
        compositeDecoderMo159961b.mo159962c(descriptor);
        return objMo160147e;
    }

    /* JADX INFO: renamed from: e */
    protected abstract Object mo160147e(Object key, Object value);

    @Override // kotlinx.serialization.SerializationStrategy
    public void serialize(Encoder encoder, Object value) {
        Intrinsics.m151744j(encoder, "encoder");
        CompositeEncoder compositeEncoderMo159989b = encoder.mo159989b(getDescriptor());
        compositeEncoderMo159989b.mo159986F(getDescriptor(), 0, this.keySerializer, mo160143a(value));
        compositeEncoderMo159989b.mo159986F(getDescriptor(), 1, this.valueSerializer, mo160145c(value));
        compositeEncoderMo159989b.mo159990c(getDescriptor());
    }
}
