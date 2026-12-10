package kotlinx.serialization.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010(\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00010\u0004B\t\b\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\r\u001a\u00020\n*\u00028\u0001H$¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f*\u00028\u0001H$¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00028\u0002H$¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\n*\u00028\u0002H$¢\u0006\u0004\b\u0014\u0010\u000eJ\u0013\u0010\u0015\u001a\u00028\u0001*\u00028\u0002H$¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0017\u001a\u00028\u0002*\u00028\u0001H$¢\u0006\u0004\b\u0017\u0010\u0016J\u001b\u0010\u001a\u001a\u00020\u0019*\u00028\u00022\u0006\u0010\u0018\u001a\u00020\nH$¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001e\u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00028\u00012\u0006\u0010\b\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J1\u0010%\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u00022\b\b\u0002\u0010$\u001a\u00020#H$¢\u0006\u0004\b%\u0010&J/\u0010(\u001a\u00020\u00192\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00028\u00022\u0006\u0010'\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nH$¢\u0006\u0004\b(\u0010)\u0082\u0001\u0002*+¨\u0006,"}, m150671d2 = {"Lkotlinx/serialization/internal/AbstractCollectionSerializer;", "Element", "Collection", "Builder", "Lkotlinx/serialization/KSerializer;", "<init>", "()V", "Lkotlinx/serialization/encoding/CompositeDecoder;", "decoder", "builder", "", "j", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/Object;)I", "e", "(Ljava/lang/Object;)I", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Ljava/util/Iterator;", "a", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "l", "(Ljava/lang/Object;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "size", "", "c", "(Ljava/lang/Object;I)V", "Lkotlinx/serialization/encoding/Decoder;", "previous", "f", "(Lkotlinx/serialization/encoding/Decoder;Ljava/lang/Object;)Ljava/lang/Object;", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "index", "", "checkIndex", "h", "(Lkotlinx/serialization/encoding/CompositeDecoder;ILjava/lang/Object;Z)V", "startIndex", "g", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/Object;II)V", "Lkotlinx/serialization/internal/CollectionLikeSerializer;", "Lkotlinx/serialization/internal/MapLikeSerializer;", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@InternalSerializationApi
public abstract class AbstractCollectionSerializer<Element, Collection, Builder> implements KSerializer<Collection> {
    private AbstractCollectionSerializer() {
    }

    public /* synthetic */ AbstractCollectionSerializer(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m160020i(AbstractCollectionSerializer abstractCollectionSerializer, CompositeDecoder compositeDecoder, int i3, Object obj, boolean z2, int i4, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if ((i4 & 8) != 0) {
            z2 = true;
        }
        abstractCollectionSerializer.mo160029h(compositeDecoder, i3, obj, z2);
    }

    /* JADX INFO: renamed from: j */
    private final int m160021j(CompositeDecoder decoder, Object builder) {
        int iMo159978v = decoder.mo159978v(getDescriptor());
        mo160024c(builder, iMo159978v);
        return iMo159978v;
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo160022a();

    /* JADX INFO: renamed from: b */
    protected abstract int mo160023b(Object obj);

    /* JADX INFO: renamed from: c */
    protected abstract void mo160024c(Object obj, int i3);

    /* JADX INFO: renamed from: d */
    protected abstract Iterator mo160025d(Object obj);

    @Override // kotlinx.serialization.DeserializationStrategy
    public Object deserialize(Decoder decoder) {
        Intrinsics.m151744j(decoder, "decoder");
        return m160027f(decoder, null);
    }

    /* JADX INFO: renamed from: e */
    protected abstract int mo160026e(Object obj);

    /* JADX INFO: renamed from: f */
    public final Object m160027f(Decoder decoder, Object previous) {
        Object objMo160022a;
        Intrinsics.m151744j(decoder, "decoder");
        if (previous == null || (objMo160022a = mo160030k(previous)) == null) {
            objMo160022a = mo160022a();
        }
        int iMo160023b = mo160023b(objMo160022a);
        CompositeDecoder compositeDecoderMo159961b = decoder.mo159961b(getDescriptor());
        if (!compositeDecoderMo159961b.mo159968k()) {
            while (true) {
                int iMo39144w = compositeDecoderMo159961b.mo39144w(getDescriptor());
                if (iMo39144w == -1) {
                    break;
                }
                m160020i(this, compositeDecoderMo159961b, iMo160023b + iMo39144w, objMo160022a, false, 8, null);
            }
        } else {
            mo160028g(compositeDecoderMo159961b, objMo160022a, iMo160023b, m160021j(compositeDecoderMo159961b, objMo160022a));
        }
        compositeDecoderMo159961b.mo159962c(getDescriptor());
        return mo160031l(objMo160022a);
    }

    /* JADX INFO: renamed from: g */
    protected abstract void mo160028g(CompositeDecoder decoder, Object builder, int startIndex, int size);

    /* JADX INFO: renamed from: h */
    protected abstract void mo160029h(CompositeDecoder decoder, int index, Object builder, boolean checkIndex);

    /* JADX INFO: renamed from: k */
    protected abstract Object mo160030k(Object obj);

    /* JADX INFO: renamed from: l */
    protected abstract Object mo160031l(Object obj);
}
