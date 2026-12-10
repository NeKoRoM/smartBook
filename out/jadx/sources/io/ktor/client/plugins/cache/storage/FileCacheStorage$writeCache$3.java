package io.ktor.client.plugins.cache.storage;

import com.google.android.gms.drive.MetadataChangeSet;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", m151441f = "FileCacheStorage.kt", m151442l = {119, 120, 121, 122, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, WebSocketProtocol.PAYLOAD_SHORT, 127, TsExtractor.TS_STREAM_TYPE_AC3, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 131, 132, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, TsExtractor.TS_STREAM_TYPE_E_AC3, 137, TsExtractor.TS_STREAM_TYPE_DTS}, m151443m = "writeCache")
final class FileCacheStorage$writeCache$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f167174l;

    /* JADX INFO: renamed from: m */
    Object f167175m;

    /* JADX INFO: renamed from: n */
    Object f167176n;

    /* JADX INFO: renamed from: o */
    Object f167177o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f167178p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ FileCacheStorage f167179q;

    /* JADX INFO: renamed from: r */
    int f167180r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileCacheStorage$writeCache$3(FileCacheStorage fileCacheStorage, Continuation continuation) {
        super(continuation);
        this.f167179q = fileCacheStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f167178p = obj;
        this.f167180r |= Integer.MIN_VALUE;
        return this.f167179q.m146565n(null, null, this);
    }
}
