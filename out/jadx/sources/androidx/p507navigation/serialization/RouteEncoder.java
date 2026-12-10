package androidx.p507navigation.serialization;

import androidx.annotation.RestrictTo;
import androidx.p507navigation.CollectionNavType;
import androidx.p507navigation.NavType;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractEncoder;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100\u00062\u0006\u0010\f\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u00020\r\"\u0004\b\u0001\u0010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\f\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001d\u0010\u000fJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R(\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\u00020$8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b \u0010'R&\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00100)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010#R\u0016\u0010-\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010,¨\u0006."}, m150671d2 = {"Landroidx/navigation/serialization/RouteEncoder;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/encoding/AbstractEncoder;", "Lkotlinx/serialization/KSerializer;", "serializer", "", "", "Landroidx/navigation/NavType;", "typeMap", "<init>", "(Lkotlinx/serialization/KSerializer;Ljava/util/Map;)V", "value", "", "L", "(Ljava/lang/Object;)V", "", "K", "(Ljava/lang/Object;)Ljava/util/Map;", "Lkotlinx/serialization/SerializationStrategy;", "e", "(Lkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "index", "", "H", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", "J", "B", "()V", "a", "Lkotlinx/serialization/KSerializer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "Lkotlinx/serialization/modules/SerializersModule;", "c", "Lkotlinx/serialization/modules/SerializersModule;", "()Lkotlinx/serialization/modules/SerializersModule;", "serializersModule", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "map", "I", "elementIndex", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
public final class RouteEncoder<T> extends AbstractEncoder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final KSerializer serializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map typeMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SerializersModule serializersModule;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map map;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int elementIndex;

    public RouteEncoder(KSerializer serializer, Map typeMap) {
        Intrinsics.m151744j(serializer, "serializer");
        Intrinsics.m151744j(typeMap, "typeMap");
        this.serializer = serializer;
        this.typeMap = typeMap;
        this.serializersModule = SerializersModuleBuildersKt.m160773a();
        this.map = new LinkedHashMap();
        this.elementIndex = -1;
    }

    /* JADX INFO: renamed from: L */
    private final void m39145L(Object value) {
        String strMo55171f = this.serializer.getDescriptor().mo55171f(this.elementIndex);
        NavType navType = (NavType) this.typeMap.get(strMo55171f);
        if (navType != null) {
            this.map.put(strMo55171f, navType instanceof CollectionNavType ? ((CollectionNavType) navType).mo38529l(value) : CollectionsKt.m151033e(navType.mo38863i(value)));
            return;
        }
        throw new IllegalStateException(("Cannot find NavType for argument " + strMo55171f + ". Please provide NavType through typeMap.").toString());
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: B */
    public void mo39146B() {
        m39145L(null);
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder
    /* JADX INFO: renamed from: H */
    public boolean mo39147H(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        this.elementIndex = index;
        return true;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder
    /* JADX INFO: renamed from: J */
    public void mo39148J(Object value) {
        Intrinsics.m151744j(value, "value");
        m39145L(value);
    }

    /* JADX INFO: renamed from: K */
    public final Map m39149K(Object value) {
        Intrinsics.m151744j(value, "value");
        super.mo39151e(this.serializer, value);
        return MapsKt.m151201B(this.map);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: a, reason: from getter */
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }

    @Override // kotlinx.serialization.encoding.AbstractEncoder, kotlinx.serialization.encoding.Encoder
    /* JADX INFO: renamed from: e */
    public void mo39151e(SerializationStrategy serializer, Object value) {
        Intrinsics.m151744j(serializer, "serializer");
        m39145L(value);
    }
}
