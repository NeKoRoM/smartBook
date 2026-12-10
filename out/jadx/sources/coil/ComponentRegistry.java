package coil;

import coil.decode.Decoder;
import coil.fetch.Fetcher;
import coil.fetch.SourceResult;
import coil.key.Keyer;
import coil.map.Mapper;
import coil.p513util.Collections;
import coil.request.Options;
import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u00010B«\u0001\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u00120\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012(\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012(\u0010\f\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0002¢\u0006\u0004\b\u000f\u0010\u0010B\t\b\u0016¢\u0006\u0004\b\u000f\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J?\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 J?\u0010$\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b$\u0010%J\r\u0010'\u001a\u00020&¢\u0006\u0004\b'\u0010(R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,RA\u0010\b\u001a,\u0012(\u0012&\u0012\u0014\u0012\u0012\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0006\b\u0001\u0012\u00020\u00010\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R9\u0010\n\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\t\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b/\u0010,R9\u0010\f\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u00070\u00050\u00028\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b-\u0010,R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00028\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b)\u0010,¨\u00061"}, m150671d2 = {"Lcoil/ComponentRegistry;", "", "", "Lcoil/intercept/Interceptor;", "interceptors", "Lkotlin/Pair;", "Lcoil/map/Mapper;", "Ljava/lang/Class;", "mappers", "Lcoil/key/Keyer;", "keyers", "Lcoil/fetch/Fetcher$Factory;", "fetcherFactories", "Lcoil/decode/Decoder$Factory;", "decoderFactories", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "()V", "data", "Lcoil/request/Options;", "options", "g", "(Ljava/lang/Object;Lcoil/request/Options;)Ljava/lang/Object;", "", "f", "(Ljava/lang/Object;Lcoil/request/Options;)Ljava/lang/String;", "Lcoil/ImageLoader;", "imageLoader", "", "startIndex", "Lcoil/fetch/Fetcher;", "j", "(Ljava/lang/Object;Lcoil/request/Options;Lcoil/ImageLoader;I)Lkotlin/Pair;", "Lcoil/fetch/SourceResult;", "result", "Lcoil/decode/Decoder;", "i", "(Lcoil/fetch/SourceResult;Lcoil/request/Options;Lcoil/ImageLoader;I)Lkotlin/Pair;", "Lcoil/ComponentRegistry$Builder;", "h", "()Lcoil/ComponentRegistry$Builder;", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Builder", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ComponentRegistry {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List interceptors;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List mappers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List keyers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List fetcherFactories;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List decoderFactories;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J7\u0010\f\u001a\u00020\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00012\u0010\u0010\t\u001a\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0010\u001a\u00020\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0014\u001a\u00020\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aR \u0010 \u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR@\u0010#\u001a(\u0012$\u0012\"\u0012\u0010\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\u0001\u0012\u0002\b\u00030\b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n0!0\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\"\u0010\u001fR<\u0010%\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n0!0\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b$\u0010\u001fR<\u0010'\u001a$\u0012 \u0012\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0012\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n0!0\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b&\u0010\u001fR \u0010)\u001a\b\u0012\u0004\u0012\u00020\u00160\u001b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b(\u0010\u001f¨\u0006*"}, m150671d2 = {"Lcoil/ComponentRegistry$Builder;", "", "<init>", "()V", "Lcoil/ComponentRegistry;", "registry", "(Lcoil/ComponentRegistry;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcoil/map/Mapper;", "mapper", "Ljava/lang/Class;", "type", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcoil/map/Mapper;Ljava/lang/Class;)Lcoil/ComponentRegistry$Builder;", "Lcoil/key/Keyer;", "keyer", "c", "(Lcoil/key/Keyer;Ljava/lang/Class;)Lcoil/ComponentRegistry$Builder;", "Lcoil/fetch/Fetcher$Factory;", "factory", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcoil/fetch/Fetcher$Factory;Ljava/lang/Class;)Lcoil/ComponentRegistry$Builder;", "Lcoil/decode/Decoder$Factory;", "a", "(Lcoil/decode/Decoder$Factory;)Lcoil/ComponentRegistry$Builder;", "e", "()Lcoil/ComponentRegistry;", "", "Lcoil/intercept/Interceptor;", "Ljava/util/List;", "getInterceptors$coil_base_release", "()Ljava/util/List;", "interceptors", "Lkotlin/Pair;", "getMappers$coil_base_release", "mappers", "getKeyers$coil_base_release", "keyers", "g", "fetcherFactories", "f", "decoderFactories", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final List interceptors;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List mappers;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final List keyers;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final List fetcherFactories;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final List decoderFactories;

        public Builder() {
            this.interceptors = new ArrayList();
            this.mappers = new ArrayList();
            this.keyers = new ArrayList();
            this.fetcherFactories = new ArrayList();
            this.decoderFactories = new ArrayList();
        }

        public Builder(ComponentRegistry componentRegistry) {
            this.interceptors = CollectionsKt.m151143r1(componentRegistry.getInterceptors());
            this.mappers = CollectionsKt.m151143r1(componentRegistry.getMappers());
            this.keyers = CollectionsKt.m151143r1(componentRegistry.getKeyers());
            this.fetcherFactories = CollectionsKt.m151143r1(componentRegistry.getFetcherFactories());
            this.decoderFactories = CollectionsKt.m151143r1(componentRegistry.getDecoderFactories());
        }

        /* JADX INFO: renamed from: a */
        public final Builder m42801a(Decoder.Factory factory) {
            this.decoderFactories.add(factory);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final Builder m42802b(Fetcher.Factory factory, Class type) {
            this.fetcherFactories.add(TuplesKt.m150704a(factory, type));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final Builder m42803c(Keyer keyer, Class type) {
            this.keyers.add(TuplesKt.m150704a(keyer, type));
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final Builder m42804d(Mapper mapper, Class type) {
            this.mappers.add(TuplesKt.m150704a(mapper, type));
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final ComponentRegistry m42805e() {
            return new ComponentRegistry(Collections.m43319a(this.interceptors), Collections.m43319a(this.mappers), Collections.m43319a(this.keyers), Collections.m43319a(this.fetcherFactories), Collections.m43319a(this.decoderFactories), null);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final List getDecoderFactories() {
            return this.decoderFactories;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final List getFetcherFactories() {
            return this.fetcherFactories;
        }
    }

    public ComponentRegistry() {
        this(CollectionsKt.m151042n(), CollectionsKt.m151042n(), CollectionsKt.m151042n(), CollectionsKt.m151042n(), CollectionsKt.m151042n());
    }

    private ComponentRegistry(List list, List list2, List list3, List list4, List list5) {
        this.interceptors = list;
        this.mappers = list2;
        this.keyers = list3;
        this.fetcherFactories = list4;
        this.decoderFactories = list5;
    }

    public /* synthetic */ ComponentRegistry(List list, List list2, List list3, List list4, List list5, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getDecoderFactories() {
        return this.decoderFactories;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getFetcherFactories() {
        return this.fetcherFactories;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getInterceptors() {
        return this.interceptors;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getKeyers() {
        return this.keyers;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getMappers() {
        return this.mappers;
    }

    /* JADX INFO: renamed from: f */
    public final String m42796f(Object data, Options options) {
        List list = this.keyers;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Pair pair = (Pair) list.get(i3);
            Keyer keyer = (Keyer) pair.getFirst();
            if (((Class) pair.getSecond()).isAssignableFrom(data.getClass())) {
                Intrinsics.m151742h(keyer, "null cannot be cast to non-null type coil.key.Keyer<kotlin.Any>");
                String strMo43046a = keyer.mo43046a(data, options);
                if (strMo43046a != null) {
                    return strMo43046a;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final Object m42797g(Object data, Options options) {
        List list = this.mappers;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Pair pair = (Pair) list.get(i3);
            Mapper mapper = (Mapper) pair.getFirst();
            if (((Class) pair.getSecond()).isAssignableFrom(data.getClass())) {
                Intrinsics.m151742h(mapper, "null cannot be cast to non-null type coil.map.Mapper<kotlin.Any, *>");
                Object objMo43049a = mapper.mo43049a(data, options);
                if (objMo43049a != null) {
                    data = objMo43049a;
                }
            }
        }
        return data;
    }

    /* JADX INFO: renamed from: h */
    public final Builder m42798h() {
        return new Builder(this);
    }

    /* JADX INFO: renamed from: i */
    public final Pair m42799i(SourceResult result, Options options, ImageLoader imageLoader, int startIndex) {
        int size = this.decoderFactories.size();
        while (startIndex < size) {
            Decoder decoderMo42872a = ((Decoder.Factory) this.decoderFactories.get(startIndex)).mo42872a(result, options, imageLoader);
            if (decoderMo42872a != null) {
                return TuplesKt.m150704a(decoderMo42872a, Integer.valueOf(startIndex));
            }
            startIndex++;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final Pair m42800j(Object data, Options options, ImageLoader imageLoader, int startIndex) {
        int size = this.fetcherFactories.size();
        while (startIndex < size) {
            Pair pair = (Pair) this.fetcherFactories.get(startIndex);
            Fetcher.Factory factory = (Fetcher.Factory) pair.getFirst();
            if (((Class) pair.getSecond()).isAssignableFrom(data.getClass())) {
                Intrinsics.m151742h(factory, "null cannot be cast to non-null type coil.fetch.Fetcher.Factory<kotlin.Any>");
                Fetcher fetcherMo42985a = factory.mo42985a(data, options, imageLoader);
                if (fetcherMo42985a != null) {
                    return TuplesKt.m150704a(fetcherMo42985a, Integer.valueOf(startIndex));
                }
            }
            startIndex++;
        }
        return null;
    }
}
