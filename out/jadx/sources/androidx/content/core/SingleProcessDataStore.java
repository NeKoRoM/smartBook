package androidx.content.core;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.p400io.CloseableKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 W*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003XYZB\u0081\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012?\b\u0002\u0010\u0011\u001a9\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t0\b\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u001a\u001a\u00028\u000021\u0010\u0019\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\tH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00028\u0000H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010!\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001fH\u0082@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J!\u0010%\u001a\u00020\u000f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000#H\u0082@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b)\u0010(J\u0013\u0010\u0018\u001a\u00020\u000fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010(J\u0013\u0010*\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b*\u0010(J\u0013\u0010+\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010(JN\u0010.\u001a\u00028\u000021\u0010\u0019\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t2\u0006\u0010-\u001a\u00020,H\u0082@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0013\u00100\u001a\u00020\u000f*\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010>\u001a\b\u0012\u0004\u0012\u00028\u0000098\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082D¢\u0006\u0006\n\u0004\b@\u0010AR\u001b\u0010G\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR&\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000I0H8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bJ\u0010K\u0012\u0004\bL\u0010MRR\u0010Q\u001a;\u00125\u00123\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00100\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000eø\u0001\u0000¢\u0006\u0006\n\u0004\bO\u0010PR \u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000S0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010U\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006["}, m150671d2 = {"Landroidx/datastore/core/SingleProcessDataStore;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/datastore/core/DataStore;", "Lkotlin/Function0;", "Ljava/io/File;", "produceFile", "Landroidx/datastore/core/Serializer;", "serializer", "", "Lkotlin/Function2;", "Landroidx/datastore/core/InitializerApi;", "Lkotlin/ParameterName;", "name", "api", "Lkotlin/coroutines/Continuation;", "", "", "initTasksList", "Landroidx/datastore/core/CorruptionHandler;", "corruptionHandler", "Lkotlinx/coroutines/CoroutineScope;", "scope", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/datastore/core/Serializer;Ljava/util/List;Landroidx/datastore/core/CorruptionHandler;Lkotlinx/coroutines/CoroutineScope;)V", "t", "transform", "a", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newData", "z", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/datastore/core/SingleProcessDataStore$Message$Read;", "read", "r", "(Landroidx/datastore/core/SingleProcessDataStore$Message$Read;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/datastore/core/SingleProcessDataStore$Message$Update;", "update", "s", "(Landroidx/datastore/core/SingleProcessDataStore$Message$Update;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "x", "w", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "y", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", TtmlNode.TAG_P, "(Ljava/io/File;)V", "Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/datastore/core/Serializer;", "c", "Landroidx/datastore/core/CorruptionHandler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/flow/Flow;", "e", "Lkotlinx/coroutines/flow/Flow;", "getData", "()Lkotlinx/coroutines/flow/Flow;", "data", "", "f", "Ljava/lang/String;", "SCRATCH_SUFFIX", "g", "Lkotlin/Lazy;", CampaignEx.JSON_KEY_AD_Q, "()Ljava/io/File;", C14170v8.h.f104164b, "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/datastore/core/State;", "h", "Lkotlinx/coroutines/flow/MutableStateFlow;", "getDownstreamFlow$annotations", "()V", "downstreamFlow", "i", "Ljava/util/List;", "initTasks", "Landroidx/datastore/core/SimpleActor;", "Landroidx/datastore/core/SingleProcessDataStore$Message;", "j", "Landroidx/datastore/core/SimpleActor;", "actor", CampaignEx.JSON_KEY_AD_K, "Companion", "Message", "UncloseableOutputStream", "datastore-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SingleProcessDataStore<T> implements DataStore<T> {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    private static final Set f36404l = new LinkedHashSet();

    /* JADX INFO: renamed from: m */
    private static final Object f36405m = new Object();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function0 produceFile;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Serializer serializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final CorruptionHandler corruptionHandler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Flow data;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String SCRATCH_SUFFIX;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy file;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final MutableStateFlow downstreamFlow;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private List initTasks;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final SimpleActor actor;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Companion;", "", "<init>", "()V", "", "", "activeFiles", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "activeFilesLock", "Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Object;", "datastore-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set m28999a() {
            return SingleProcessDataStore.f36404l;
        }

        /* JADX INFO: renamed from: b */
        public final Object m29000b() {
            return SingleProcessDataStore.f36405m;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m150671d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Message;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "<init>", "()V", "Read", "Update", "Landroidx/datastore/core/SingleProcessDataStore$Message$Read;", "Landroidx/datastore/core/SingleProcessDataStore$Message$Update;", "datastore-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    static abstract class Message<T> {

        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m150671d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Message$Read;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/datastore/core/SingleProcessDataStore$Message;", "Landroidx/datastore/core/State;", "lastState", "<init>", "(Landroidx/datastore/core/State;)V", "a", "Landroidx/datastore/core/State;", "()Landroidx/datastore/core/State;", "datastore-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Read<T> extends Message<T> {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final State lastState;

            public Read(State state) {
                super(null);
                this.lastState = state;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public State getLastState() {
                return this.lastState;
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002Bc\u00121\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011RE\u0010\t\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00038\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u0016\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, m150671d2 = {"Landroidx/datastore/core/SingleProcessDataStore$Message$Update;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/datastore/core/SingleProcessDataStore$Message;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "t", "Lkotlin/coroutines/Continuation;", "", "transform", "Lkotlinx/coroutines/CompletableDeferred;", "ack", "Landroidx/datastore/core/State;", "lastState", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlinx/coroutines/CompletableDeferred;Landroidx/datastore/core/State;Lkotlin/coroutines/CoroutineContext;)V", "a", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CompletableDeferred;", "()Lkotlinx/coroutines/CompletableDeferred;", "c", "Landroidx/datastore/core/State;", "()Landroidx/datastore/core/State;", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "datastore-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
        public static final class Update<T> extends Message<T> {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final Function2 transform;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final CompletableDeferred ack;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final State lastState;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata */
            private final CoroutineContext callerContext;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Update(Function2 transform, CompletableDeferred ack, State state, CoroutineContext callerContext) {
                super(null);
                Intrinsics.m151744j(transform, "transform");
                Intrinsics.m151744j(ack, "ack");
                Intrinsics.m151744j(callerContext, "callerContext");
                this.transform = transform;
                this.ack = ack;
                this.lastState = state;
                this.callerContext = callerContext;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final CompletableDeferred getAck() {
                return this.ack;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final CoroutineContext getCallerContext() {
                return this.callerContext;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public State getLastState() {
                return this.lastState;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Function2 getTransform() {
                return this.transform;
            }
        }

        private Message() {
        }

        public /* synthetic */ Message(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\fJ'\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Landroidx/datastore/core/SingleProcessDataStore$UncloseableOutputStream;", "Ljava/io/OutputStream;", "Ljava/io/FileOutputStream;", "fileOutputStream", "<init>", "(Ljava/io/FileOutputStream;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "write", "(I)V", "", "([B)V", "bytes", "off", "len", "([BII)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "flush", "Ljava/io/FileOutputStream;", "getFileOutputStream", "()Ljava/io/FileOutputStream;", "datastore-core"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class UncloseableOutputStream extends OutputStream {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final FileOutputStream fileOutputStream;

        public UncloseableOutputStream(FileOutputStream fileOutputStream) {
            Intrinsics.m151744j(fileOutputStream, "fileOutputStream");
            this.fileOutputStream = fileOutputStream;
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.fileOutputStream.flush();
        }

        @Override // java.io.OutputStream
        public void write(int b3) throws IOException {
            this.fileOutputStream.write(b3);
        }

        @Override // java.io.OutputStream
        public void write(byte[] b3) throws IOException {
            Intrinsics.m151744j(b3, "b");
            this.fileOutputStream.write(b3);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bytes, int off, int len) throws IOException {
            Intrinsics.m151744j(bytes, "bytes");
            this.fileOutputStream.write(bytes, off, len);
        }
    }

    public SingleProcessDataStore(Function0 produceFile, Serializer serializer, List initTasksList, CorruptionHandler corruptionHandler, CoroutineScope scope) {
        Intrinsics.m151744j(produceFile, "produceFile");
        Intrinsics.m151744j(serializer, "serializer");
        Intrinsics.m151744j(initTasksList, "initTasksList");
        Intrinsics.m151744j(corruptionHandler, "corruptionHandler");
        Intrinsics.m151744j(scope, "scope");
        this.produceFile = produceFile;
        this.serializer = serializer;
        this.corruptionHandler = corruptionHandler;
        this.scope = scope;
        this.data = FlowKt.m159074F(new SingleProcessDataStore$data$1(this, null));
        this.SCRATCH_SUFFIX = ".tmp";
        this.file = LazyKt.m150666b(new Function0<File>() { // from class: androidx.datastore.core.SingleProcessDataStore$file$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                File file = (File) this.f36438g.produceFile.invoke();
                String it = file.getAbsolutePath();
                SingleProcessDataStore.Companion companion = SingleProcessDataStore.INSTANCE;
                synchronized (companion.m29000b()) {
                    if (companion.m28999a().contains(it)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + file + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    Set setM28999a = companion.m28999a();
                    Intrinsics.m151743i(it, "it");
                    setM28999a.add(it);
                }
                return file;
            }
        });
        this.downstreamFlow = StateFlowKt.m159308a(UnInitialized.f36502a);
        this.initTasks = CollectionsKt.m151137o1(initTasksList);
        this.actor = new SimpleActor(scope, new Function1<Throwable, Unit>() { // from class: androidx.datastore.core.SingleProcessDataStore$actor$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable th) {
                if (th != null) {
                    this.f36422g.downstreamFlow.setValue(new Final(th));
                }
                SingleProcessDataStore.Companion companion = SingleProcessDataStore.INSTANCE;
                Object objM29000b = companion.m29000b();
                SingleProcessDataStore singleProcessDataStore = this.f36422g;
                synchronized (objM29000b) {
                    companion.m28999a().remove(singleProcessDataStore.m28989q().getAbsolutePath());
                    Unit unit = Unit.f175455a;
                }
            }
        }, new Function2<Message<T>, Throwable, Unit>() { // from class: androidx.datastore.core.SingleProcessDataStore$actor$2
            /* JADX INFO: renamed from: b */
            public final void m29006b(SingleProcessDataStore.Message msg, Throwable th) {
                Intrinsics.m151744j(msg, "msg");
                if (msg instanceof SingleProcessDataStore.Message.Update) {
                    CompletableDeferred ack = ((SingleProcessDataStore.Message.Update) msg).getAck();
                    if (th == null) {
                        th = new CancellationException("DataStore scope was cancelled before updateData could complete");
                    }
                    ack.mo158354e(th);
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m29006b((SingleProcessDataStore.Message) obj, (Throwable) obj2);
                return Unit.f175455a;
            }
        }, new SingleProcessDataStore$actor$3(this, null));
    }

    /* JADX INFO: renamed from: p */
    private final void m28988p(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (!parentFile.isDirectory()) {
            throw new IOException(Intrinsics.m151753s("Unable to create parent directories of ", file));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final File m28989q() {
        return (File) this.file.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final Object m28990r(Message.Read read, Continuation continuation) {
        State state = (State) this.downstreamFlow.getValue();
        if (!(state instanceof Data)) {
            if (state instanceof ReadException) {
                if (state == read.getLastState()) {
                    Object objM28994v = m28994v(continuation);
                    return objM28994v == IntrinsicsKt.m151432f() ? objM28994v : Unit.f175455a;
                }
            } else {
                if (Intrinsics.m151739e(state, UnInitialized.f36502a)) {
                    Object objM28994v2 = m28994v(continuation);
                    return objM28994v2 == IntrinsicsKt.m151432f() ? objM28994v2 : Unit.f175455a;
                }
                if (state instanceof Final) {
                    throw new IllegalStateException("Can't read in final state.");
                }
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.datastore.core.SingleProcessDataStore$Message$Update, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [androidx.datastore.core.SingleProcessDataStore$Message$Update] */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlinx.coroutines.CompletableDeferred] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX INFO: renamed from: s */
    public final Object m28991s(Message.Update update, Continuation continuation) {
        SingleProcessDataStore$handleUpdate$1 singleProcessDataStore$handleUpdate$1;
        Object objM150685b;
        ?? r9;
        CompletableDeferred ack;
        SingleProcessDataStore<T> singleProcessDataStore;
        Object objM28997y;
        ?? r10;
        CompletableDeferred completableDeferred;
        if (continuation instanceof SingleProcessDataStore$handleUpdate$1) {
            singleProcessDataStore$handleUpdate$1 = (SingleProcessDataStore$handleUpdate$1) continuation;
            int i3 = singleProcessDataStore$handleUpdate$1.f36444q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$handleUpdate$1.f36444q = i3 - Integer.MIN_VALUE;
            } else {
                singleProcessDataStore$handleUpdate$1 = new SingleProcessDataStore$handleUpdate$1(this, continuation);
            }
        } else {
            singleProcessDataStore$handleUpdate$1 = new SingleProcessDataStore$handleUpdate$1(this, continuation);
        }
        Object obj = singleProcessDataStore$handleUpdate$1.f36442o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleProcessDataStore$handleUpdate$1.f36444q;
        boolean z2 = true;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    completableDeferred = (CompletableDeferred) singleProcessDataStore$handleUpdate$1.f36439l;
                } else if (i4 == 2) {
                    CompletableDeferred completableDeferred2 = (CompletableDeferred) singleProcessDataStore$handleUpdate$1.f36441n;
                    singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$handleUpdate$1.f36440m;
                    Message.Update update2 = (Message.Update) singleProcessDataStore$handleUpdate$1.f36439l;
                    ResultKt.m150695b(obj);
                    ack = completableDeferred2;
                    r10 = update2;
                } else {
                    if (i4 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    completableDeferred = (CompletableDeferred) singleProcessDataStore$handleUpdate$1.f36439l;
                }
                ResultKt.m150695b(obj);
                update = completableDeferred;
                objM150685b = Result.m150685b(obj);
                r9 = update;
                CompletableDeferredKt.m158362c(r9, objM150685b);
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            ack = update.getAck();
            try {
                Result.Companion companion = Result.INSTANCE;
                State state = (State) this.downstreamFlow.getValue();
                if (state instanceof Data) {
                    Function2 transform = update.getTransform();
                    CoroutineContext callerContext = update.getCallerContext();
                    singleProcessDataStore$handleUpdate$1.f36439l = ack;
                    singleProcessDataStore$handleUpdate$1.f36444q = 1;
                    objM28997y = m28997y(transform, callerContext, singleProcessDataStore$handleUpdate$1);
                    if (objM28997y == objF) {
                        return objF;
                    }
                } else {
                    if (!(state instanceof ReadException)) {
                        z2 = state instanceof UnInitialized;
                    }
                    if (!z2) {
                        if (state instanceof Final) {
                            throw ((Final) state).getFinalException();
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    if (state != update.getLastState()) {
                        throw ((ReadException) state).getReadException();
                    }
                    singleProcessDataStore$handleUpdate$1.f36439l = update;
                    singleProcessDataStore$handleUpdate$1.f36440m = this;
                    singleProcessDataStore$handleUpdate$1.f36441n = ack;
                    singleProcessDataStore$handleUpdate$1.f36444q = 2;
                    if (m28993u(singleProcessDataStore$handleUpdate$1) == objF) {
                        return objF;
                    }
                    singleProcessDataStore = this;
                    r10 = update;
                }
                CompletableDeferred completableDeferred3 = ack;
                obj = objM28997y;
                update = completableDeferred3;
                objM150685b = Result.m150685b(obj);
                r9 = update;
            } catch (Throwable th) {
                th = th;
                update = ack;
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
                r9 = update;
            }
            CompletableDeferredKt.m158362c(r9, objM150685b);
            return Unit.f175455a;
            Function2 transform2 = r10.getTransform();
            CoroutineContext callerContext2 = r10.getCallerContext();
            singleProcessDataStore$handleUpdate$1.f36439l = ack;
            singleProcessDataStore$handleUpdate$1.f36440m = null;
            singleProcessDataStore$handleUpdate$1.f36441n = null;
            singleProcessDataStore$handleUpdate$1.f36444q = 3;
            objM28997y = singleProcessDataStore.m28997y(transform2, callerContext2, singleProcessDataStore$handleUpdate$1);
            if (objM28997y == objF) {
                return objF;
            }
            CompletableDeferred completableDeferred4 = ack;
            obj = objM28997y;
            update = completableDeferred4;
            objM150685b = Result.m150685b(obj);
            r9 = update;
        } catch (Throwable th2) {
            th = th2;
        }
        CompletableDeferredKt.m158362c(r9, objM150685b);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00de  */
    /* JADX WARN: Code duplicated, block: B:42:0x0114 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0115  */
    /* JADX WARN: Code duplicated, block: B:47:0x0126  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:? A[LOOP:0: B:34:0x00d8->B:60:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m28992t(Continuation continuation) throws CorruptionException, FileNotFoundException {
        SingleProcessDataStore$readAndInit$1 singleProcessDataStore$readAndInit$1;
        Mutex mutexM159734b;
        Ref.ObjectRef objectRef;
        SingleProcessDataStore<T> singleProcessDataStore;
        Ref.ObjectRef objectRef2;
        SingleProcessDataStore<T> singleProcessDataStore2;
        Ref.ObjectRef objectRef3;
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$1;
        Iterator<T> it;
        Mutex mutex;
        Ref.BooleanRef booleanRef;
        Ref.BooleanRef booleanRef2;
        SingleProcessDataStore<T> singleProcessDataStore3;
        Ref.ObjectRef objectRef4;
        Mutex mutex2;
        Function2 function2;
        if (continuation instanceof SingleProcessDataStore$readAndInit$1) {
            singleProcessDataStore$readAndInit$1 = (SingleProcessDataStore$readAndInit$1) continuation;
            int i3 = singleProcessDataStore$readAndInit$1.f36453t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInit$1.f36453t = i3 - Integer.MIN_VALUE;
            } else {
                singleProcessDataStore$readAndInit$1 = new SingleProcessDataStore$readAndInit$1(this, continuation);
            }
        } else {
            singleProcessDataStore$readAndInit$1 = new SingleProcessDataStore$readAndInit$1(this, continuation);
        }
        Object objM28996x = singleProcessDataStore$readAndInit$1.f36451r;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleProcessDataStore$readAndInit$1.f36453t;
        if (i4 != 0) {
            if (i4 == 1) {
                objectRef = (Ref.ObjectRef) singleProcessDataStore$readAndInit$1.f36448o;
                objectRef2 = (Ref.ObjectRef) singleProcessDataStore$readAndInit$1.f36447n;
                mutexM159734b = (Mutex) singleProcessDataStore$readAndInit$1.f36446m;
                singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInit$1.f36445l;
                ResultKt.m150695b(objM28996x);
            } else if (i4 == 2) {
                it = (Iterator) singleProcessDataStore$readAndInit$1.f36450q;
                singleProcessDataStore$readAndInit$api$1 = (SingleProcessDataStore$readAndInit$api$1) singleProcessDataStore$readAndInit$1.f36449p;
                booleanRef = (Ref.BooleanRef) singleProcessDataStore$readAndInit$1.f36448o;
                objectRef3 = (Ref.ObjectRef) singleProcessDataStore$readAndInit$1.f36447n;
                mutex = (Mutex) singleProcessDataStore$readAndInit$1.f36446m;
                singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$1.f36445l;
                ResultKt.m150695b(objM28996x);
                while (it.hasNext()) {
                    function2 = (Function2) it.next();
                    singleProcessDataStore$readAndInit$1.f36445l = singleProcessDataStore2;
                    singleProcessDataStore$readAndInit$1.f36446m = mutex;
                    singleProcessDataStore$readAndInit$1.f36447n = objectRef3;
                    singleProcessDataStore$readAndInit$1.f36448o = booleanRef;
                    singleProcessDataStore$readAndInit$1.f36449p = singleProcessDataStore$readAndInit$api$1;
                    singleProcessDataStore$readAndInit$1.f36450q = it;
                    singleProcessDataStore$readAndInit$1.f36453t = 2;
                    if (function2.invoke(singleProcessDataStore$readAndInit$api$1, singleProcessDataStore$readAndInit$1) == objF) {
                        return objF;
                    }
                }
                booleanRef2 = booleanRef;
                objectRef2 = objectRef3;
                mutexM159734b = mutex;
                singleProcessDataStore3 = singleProcessDataStore2;
                singleProcessDataStore3.initTasks = null;
                singleProcessDataStore$readAndInit$1.f36445l = singleProcessDataStore3;
                singleProcessDataStore$readAndInit$1.f36446m = objectRef2;
                singleProcessDataStore$readAndInit$1.f36447n = booleanRef2;
                singleProcessDataStore$readAndInit$1.f36448o = mutexM159734b;
                singleProcessDataStore$readAndInit$1.f36449p = null;
                singleProcessDataStore$readAndInit$1.f36450q = null;
                singleProcessDataStore$readAndInit$1.f36453t = 3;
                if (mutexM159734b.mo159705d(null, singleProcessDataStore$readAndInit$1) == objF) {
                    return objF;
                }
                objectRef4 = objectRef2;
                mutex2 = mutexM159734b;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) singleProcessDataStore$readAndInit$1.f36448o;
                booleanRef2 = (Ref.BooleanRef) singleProcessDataStore$readAndInit$1.f36447n;
                objectRef4 = (Ref.ObjectRef) singleProcessDataStore$readAndInit$1.f36446m;
                singleProcessDataStore3 = (SingleProcessDataStore) singleProcessDataStore$readAndInit$1.f36445l;
                ResultKt.m150695b(objM28996x);
            }
            try {
                booleanRef2.f175962b = true;
                Unit unit = Unit.f175455a;
                mutex2.mo159706e(null);
                MutableStateFlow mutableStateFlow = singleProcessDataStore3.downstreamFlow;
                Object obj = objectRef4.f175969b;
                mutableStateFlow.setValue(new Data(obj, obj != null ? obj.hashCode() : 0));
                return Unit.f175455a;
            } catch (Throwable th) {
                mutex2.mo159706e(null);
                throw th;
            }
        }
        ResultKt.m150695b(objM28996x);
        if (!(Intrinsics.m151739e(this.downstreamFlow.getValue(), UnInitialized.f36502a) || (this.downstreamFlow.getValue() instanceof ReadException))) {
            throw new IllegalStateException("Check failed.");
        }
        mutexM159734b = MutexKt.m159734b(false, 1, null);
        objectRef = new Ref.ObjectRef();
        singleProcessDataStore$readAndInit$1.f36445l = this;
        singleProcessDataStore$readAndInit$1.f36446m = mutexM159734b;
        singleProcessDataStore$readAndInit$1.f36447n = objectRef;
        singleProcessDataStore$readAndInit$1.f36448o = objectRef;
        singleProcessDataStore$readAndInit$1.f36453t = 1;
        objM28996x = m28996x(singleProcessDataStore$readAndInit$1);
        if (objM28996x == objF) {
            return objF;
        }
        singleProcessDataStore = this;
        objectRef2 = objectRef;
        objectRef.f175969b = objM28996x;
        Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
        SingleProcessDataStore$readAndInit$api$1 singleProcessDataStore$readAndInit$api$2 = new SingleProcessDataStore$readAndInit$api$1(mutexM159734b, booleanRef3, objectRef2, singleProcessDataStore);
        List list = singleProcessDataStore.initTasks;
        if (list == null) {
            booleanRef2 = booleanRef3;
            singleProcessDataStore3 = singleProcessDataStore;
        } else {
            singleProcessDataStore2 = singleProcessDataStore;
            objectRef3 = objectRef2;
            singleProcessDataStore$readAndInit$api$1 = singleProcessDataStore$readAndInit$api$2;
            it = list.iterator();
            mutex = mutexM159734b;
            booleanRef = booleanRef3;
            while (it.hasNext()) {
                function2 = (Function2) it.next();
                singleProcessDataStore$readAndInit$1.f36445l = singleProcessDataStore2;
                singleProcessDataStore$readAndInit$1.f36446m = mutex;
                singleProcessDataStore$readAndInit$1.f36447n = objectRef3;
                singleProcessDataStore$readAndInit$1.f36448o = booleanRef;
                singleProcessDataStore$readAndInit$1.f36449p = singleProcessDataStore$readAndInit$api$1;
                singleProcessDataStore$readAndInit$1.f36450q = it;
                singleProcessDataStore$readAndInit$1.f36453t = 2;
                if (function2.invoke(singleProcessDataStore$readAndInit$api$1, singleProcessDataStore$readAndInit$1) == objF) {
                    return objF;
                }
            }
            booleanRef2 = booleanRef;
            objectRef2 = objectRef3;
            mutexM159734b = mutex;
            singleProcessDataStore3 = singleProcessDataStore2;
        }
        singleProcessDataStore3.initTasks = null;
        singleProcessDataStore$readAndInit$1.f36445l = singleProcessDataStore3;
        singleProcessDataStore$readAndInit$1.f36446m = objectRef2;
        singleProcessDataStore$readAndInit$1.f36447n = booleanRef2;
        singleProcessDataStore$readAndInit$1.f36448o = mutexM159734b;
        singleProcessDataStore$readAndInit$1.f36449p = null;
        singleProcessDataStore$readAndInit$1.f36450q = null;
        singleProcessDataStore$readAndInit$1.f36453t = 3;
        if (mutexM159734b.mo159705d(null, singleProcessDataStore$readAndInit$1) == objF) {
            return objF;
        }
        objectRef4 = objectRef2;
        mutex2 = mutexM159734b;
        booleanRef2.f175962b = true;
        Unit unit2 = Unit.f175455a;
        mutex2.mo159706e(null);
        MutableStateFlow mutableStateFlow2 = singleProcessDataStore3.downstreamFlow;
        Object obj2 = objectRef4.f175969b;
        mutableStateFlow2.setValue(new Data(obj2, obj2 != null ? obj2.hashCode() : 0));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public final Object m28993u(Continuation continuation) throws Throwable {
        SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1;
        SingleProcessDataStore<T> singleProcessDataStore;
        if (continuation instanceof SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) {
            singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = (SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) continuation;
            int i3 = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f36469o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f36469o = i3 - Integer.MIN_VALUE;
            } else {
                singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1(this, continuation);
            }
        } else {
            singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1(this, continuation);
        }
        Object obj = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f36467m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f36469o;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f36466l;
            try {
                ResultKt.m150695b(obj);
                return Unit.f175455a;
            } catch (Throwable th) {
                th = th;
                singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
                throw th;
            }
        }
        ResultKt.m150695b(obj);
        try {
            singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f36466l = this;
            singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1.f36469o = 1;
            if (m28992t(singleProcessDataStore$readAndInitOrPropagateAndThrowFailure$1) == objF) {
                return objF;
            }
            return Unit.f175455a;
        } catch (Throwable th2) {
            th = th2;
            singleProcessDataStore = this;
            singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: v */
    public final Object m28994v(Continuation continuation) {
        SingleProcessDataStore$readAndInitOrPropagateFailure$1 singleProcessDataStore$readAndInitOrPropagateFailure$1;
        SingleProcessDataStore<T> singleProcessDataStore;
        if (continuation instanceof SingleProcessDataStore$readAndInitOrPropagateFailure$1) {
            singleProcessDataStore$readAndInitOrPropagateFailure$1 = (SingleProcessDataStore$readAndInitOrPropagateFailure$1) continuation;
            int i3 = singleProcessDataStore$readAndInitOrPropagateFailure$1.f36473o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readAndInitOrPropagateFailure$1.f36473o = i3 - Integer.MIN_VALUE;
            } else {
                singleProcessDataStore$readAndInitOrPropagateFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateFailure$1(this, continuation);
            }
        } else {
            singleProcessDataStore$readAndInitOrPropagateFailure$1 = new SingleProcessDataStore$readAndInitOrPropagateFailure$1(this, continuation);
        }
        Object obj = singleProcessDataStore$readAndInitOrPropagateFailure$1.f36471m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleProcessDataStore$readAndInitOrPropagateFailure$1.f36473o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            try {
                singleProcessDataStore$readAndInitOrPropagateFailure$1.f36470l = this;
                singleProcessDataStore$readAndInitOrPropagateFailure$1.f36473o = 1;
                if (m28992t(singleProcessDataStore$readAndInitOrPropagateFailure$1) == objF) {
                    return objF;
                }
            } catch (Throwable th) {
                th = th;
                singleProcessDataStore = this;
                singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readAndInitOrPropagateFailure$1.f36470l;
            try {
                ResultKt.m150695b(obj);
            } catch (Throwable th2) {
                th = th2;
                singleProcessDataStore.downstreamFlow.setValue(new ReadException(th));
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.datastore.core.SingleProcessDataStore$readData$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.datastore.core.SingleProcessDataStore] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.FileInputStream, java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [androidx.datastore.core.Serializer] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: w */
    public final Object m28995w(Continuation continuation) throws FileNotFoundException {
        ?? singleProcessDataStore$readData$1;
        ?? fileInputStream;
        Throwable th;
        ?? r2;
        if (continuation instanceof SingleProcessDataStore$readData$1) {
            SingleProcessDataStore$readData$1 singleProcessDataStore$readData$2 = (SingleProcessDataStore$readData$1) continuation;
            int i3 = singleProcessDataStore$readData$2.f36479q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readData$2.f36479q = i3 - Integer.MIN_VALUE;
                singleProcessDataStore$readData$1 = singleProcessDataStore$readData$2;
            } else {
                singleProcessDataStore$readData$1 = new SingleProcessDataStore$readData$1(this, continuation);
            }
        } else {
            singleProcessDataStore$readData$1 = new SingleProcessDataStore$readData$1(this, continuation);
        }
        Object from = singleProcessDataStore$readData$1.f36477o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleProcessDataStore$readData$1.f36479q;
        try {
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) singleProcessDataStore$readData$1.f36476n;
                fileInputStream = (Closeable) singleProcessDataStore$readData$1.f36475m;
                singleProcessDataStore$readData$1 = (SingleProcessDataStore) singleProcessDataStore$readData$1.f36474l;
                try {
                    ResultKt.m150695b(from);
                    r2 = fileInputStream;
                    CloseableKt.m151481a(r2, th);
                    return from;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.m151481a(fileInputStream, th);
                        throw th3;
                    }
                }
            }
            ResultKt.m150695b(from);
            try {
                fileInputStream = new FileInputStream(m28989q());
                try {
                    ?? r6 = this.serializer;
                    singleProcessDataStore$readData$1.f36474l = this;
                    singleProcessDataStore$readData$1.f36475m = fileInputStream;
                    singleProcessDataStore$readData$1.f36476n = null;
                    singleProcessDataStore$readData$1.f36479q = 1;
                    from = r6.readFrom(fileInputStream, singleProcessDataStore$readData$1);
                    if (from == objF) {
                        return objF;
                    }
                    th = null;
                    r2 = fileInputStream;
                    CloseableKt.m151481a(r2, th);
                    return from;
                } catch (Throwable th4) {
                    th = th4;
                    singleProcessDataStore$readData$1 = this;
                    throw th;
                }
            } catch (FileNotFoundException e3) {
                e = e3;
                singleProcessDataStore$readData$1 = this;
                if (singleProcessDataStore$readData$1.m28989q().exists()) {
                    throw e;
                }
                return singleProcessDataStore$readData$1.serializer.getDefaultValue();
            }
        } catch (FileNotFoundException e4) {
            e = e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:39:0x0085 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x0086  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: x */
    public final Object m28996x(Continuation continuation) throws CorruptionException, FileNotFoundException {
        SingleProcessDataStore$readDataOrHandleCorruption$1 singleProcessDataStore$readDataOrHandleCorruption$1;
        SingleProcessDataStore<T> singleProcessDataStore;
        Object objMo28955a;
        CorruptionException corruptionException;
        SingleProcessDataStore<T> singleProcessDataStore2;
        CorruptionException corruptionException2;
        if (continuation instanceof SingleProcessDataStore$readDataOrHandleCorruption$1) {
            singleProcessDataStore$readDataOrHandleCorruption$1 = (SingleProcessDataStore$readDataOrHandleCorruption$1) continuation;
            int i3 = singleProcessDataStore$readDataOrHandleCorruption$1.f36484p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$readDataOrHandleCorruption$1.f36484p = i3 - Integer.MIN_VALUE;
            } else {
                singleProcessDataStore$readDataOrHandleCorruption$1 = new SingleProcessDataStore$readDataOrHandleCorruption$1(this, continuation);
            }
        } else {
            singleProcessDataStore$readDataOrHandleCorruption$1 = new SingleProcessDataStore$readDataOrHandleCorruption$1(this, continuation);
        }
        Object objM28995w = singleProcessDataStore$readDataOrHandleCorruption$1.f36482n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleProcessDataStore$readDataOrHandleCorruption$1.f36484p;
        if (i4 == 0) {
            ResultKt.m150695b(objM28995w);
            try {
                singleProcessDataStore$readDataOrHandleCorruption$1.f36480l = this;
                singleProcessDataStore$readDataOrHandleCorruption$1.f36484p = 1;
                objM28995w = m28995w(singleProcessDataStore$readDataOrHandleCorruption$1);
                return objM28995w == objF ? objF : objM28995w;
            } catch (CorruptionException e3) {
                e = e3;
                singleProcessDataStore = this;
                CorruptionHandler corruptionHandler = singleProcessDataStore.corruptionHandler;
                singleProcessDataStore$readDataOrHandleCorruption$1.f36480l = singleProcessDataStore;
                singleProcessDataStore$readDataOrHandleCorruption$1.f36481m = e;
                singleProcessDataStore$readDataOrHandleCorruption$1.f36484p = 2;
                objMo28955a = corruptionHandler.mo28955a(e, singleProcessDataStore$readDataOrHandleCorruption$1);
                if (objMo28955a == objF) {
                    return objF;
                }
                SingleProcessDataStore<T> singleProcessDataStore3 = singleProcessDataStore;
                corruptionException = e;
                objM28995w = objMo28955a;
                singleProcessDataStore2 = singleProcessDataStore3;
                singleProcessDataStore$readDataOrHandleCorruption$1.f36480l = corruptionException;
                singleProcessDataStore$readDataOrHandleCorruption$1.f36481m = objM28995w;
                singleProcessDataStore$readDataOrHandleCorruption$1.f36484p = 3;
                if (singleProcessDataStore2.m28998z(objM28995w, singleProcessDataStore$readDataOrHandleCorruption$1) == objF) {
                    return objF;
                }
                return objM28995w;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                corruptionException = (CorruptionException) singleProcessDataStore$readDataOrHandleCorruption$1.f36481m;
                singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$readDataOrHandleCorruption$1.f36480l;
                ResultKt.m150695b(objM28995w);
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = singleProcessDataStore$readDataOrHandleCorruption$1.f36481m;
                corruptionException2 = (CorruptionException) singleProcessDataStore$readDataOrHandleCorruption$1.f36480l;
                try {
                    ResultKt.m150695b(objM28995w);
                    return obj;
                } catch (IOException e4) {
                    e = e4;
                }
            }
            ExceptionsKt.m150662a(corruptionException2, e);
            throw corruptionException2;
        }
        singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$readDataOrHandleCorruption$1.f36480l;
        try {
            ResultKt.m150695b(objM28995w);
        } catch (CorruptionException e5) {
            e = e5;
            CorruptionHandler corruptionHandler2 = singleProcessDataStore.corruptionHandler;
            singleProcessDataStore$readDataOrHandleCorruption$1.f36480l = singleProcessDataStore;
            singleProcessDataStore$readDataOrHandleCorruption$1.f36481m = e;
            singleProcessDataStore$readDataOrHandleCorruption$1.f36484p = 2;
            objMo28955a = corruptionHandler2.mo28955a(e, singleProcessDataStore$readDataOrHandleCorruption$1);
            if (objMo28955a == objF) {
                return objF;
            }
            SingleProcessDataStore<T> singleProcessDataStore4 = singleProcessDataStore;
            corruptionException = e;
            objM28995w = objMo28955a;
            singleProcessDataStore2 = singleProcessDataStore4;
            singleProcessDataStore$readDataOrHandleCorruption$1.f36480l = corruptionException;
            singleProcessDataStore$readDataOrHandleCorruption$1.f36481m = objM28995w;
            singleProcessDataStore$readDataOrHandleCorruption$1.f36484p = 3;
            if (singleProcessDataStore2.m28998z(objM28995w, singleProcessDataStore$readDataOrHandleCorruption$1) == objF) {
                return objF;
            }
            return objM28995w;
        }
        try {
            singleProcessDataStore$readDataOrHandleCorruption$1.f36480l = corruptionException;
            singleProcessDataStore$readDataOrHandleCorruption$1.f36481m = objM28995w;
            singleProcessDataStore$readDataOrHandleCorruption$1.f36484p = 3;
            if (singleProcessDataStore2.m28998z(objM28995w, singleProcessDataStore$readDataOrHandleCorruption$1) == objF) {
                return objF;
            }
            return objM28995w;
        } catch (IOException e6) {
            e = e6;
            corruptionException2 = corruptionException;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y */
    public final Object m28997y(Function2 function2, CoroutineContext coroutineContext, Continuation continuation) {
        SingleProcessDataStore$transformAndWrite$1 singleProcessDataStore$transformAndWrite$1;
        Data data;
        Object obj;
        SingleProcessDataStore<T> singleProcessDataStore;
        SingleProcessDataStore<T> singleProcessDataStore2;
        int iHashCode;
        if (continuation instanceof SingleProcessDataStore$transformAndWrite$1) {
            singleProcessDataStore$transformAndWrite$1 = (SingleProcessDataStore$transformAndWrite$1) continuation;
            int i3 = singleProcessDataStore$transformAndWrite$1.f36490q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$transformAndWrite$1.f36490q = i3 - Integer.MIN_VALUE;
            } else {
                singleProcessDataStore$transformAndWrite$1 = new SingleProcessDataStore$transformAndWrite$1(this, continuation);
            }
        } else {
            singleProcessDataStore$transformAndWrite$1 = new SingleProcessDataStore$transformAndWrite$1(this, continuation);
        }
        Object obj2 = singleProcessDataStore$transformAndWrite$1.f36488o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleProcessDataStore$transformAndWrite$1.f36490q;
        if (i4 != 0) {
            if (i4 == 1) {
                obj = singleProcessDataStore$transformAndWrite$1.f36487n;
                data = (Data) singleProcessDataStore$transformAndWrite$1.f36486m;
                singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$transformAndWrite$1.f36485l;
                ResultKt.m150695b(obj2);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = singleProcessDataStore$transformAndWrite$1.f36486m;
                singleProcessDataStore2 = (SingleProcessDataStore) singleProcessDataStore$transformAndWrite$1.f36485l;
                ResultKt.m150695b(obj2);
            }
            MutableStateFlow mutableStateFlow = singleProcessDataStore2.downstreamFlow;
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            mutableStateFlow.setValue(new Data(obj, iHashCode));
            return obj;
        }
        ResultKt.m150695b(obj2);
        Data data2 = (Data) this.downstreamFlow.getValue();
        data2.m28956a();
        Object value = data2.getValue();
        SingleProcessDataStore$transformAndWrite$newData$1 singleProcessDataStore$transformAndWrite$newData$1 = new SingleProcessDataStore$transformAndWrite$newData$1(function2, value, null);
        singleProcessDataStore$transformAndWrite$1.f36485l = this;
        singleProcessDataStore$transformAndWrite$1.f36486m = data2;
        singleProcessDataStore$transformAndWrite$1.f36487n = value;
        singleProcessDataStore$transformAndWrite$1.f36490q = 1;
        Object objM158288g = BuildersKt.m158288g(coroutineContext, singleProcessDataStore$transformAndWrite$newData$1, singleProcessDataStore$transformAndWrite$1);
        if (objM158288g == objF) {
            return objF;
        }
        data = data2;
        obj2 = objM158288g;
        obj = value;
        singleProcessDataStore = this;
        data.m28956a();
        if (!Intrinsics.m151739e(obj, obj2)) {
            singleProcessDataStore$transformAndWrite$1.f36485l = singleProcessDataStore;
            singleProcessDataStore$transformAndWrite$1.f36486m = obj2;
            singleProcessDataStore$transformAndWrite$1.f36487n = null;
            singleProcessDataStore$transformAndWrite$1.f36490q = 2;
            if (singleProcessDataStore.m28998z(obj2, singleProcessDataStore$transformAndWrite$1) == objF) {
                return objF;
            }
            obj = obj2;
            singleProcessDataStore2 = singleProcessDataStore;
            MutableStateFlow mutableStateFlow2 = singleProcessDataStore2.downstreamFlow;
            if (obj != null) {
                iHashCode = obj.hashCode();
            } else {
                iHashCode = 0;
            }
            mutableStateFlow2.setValue(new Data(obj, iHashCode));
        }
        return obj;
    }

    @Override // androidx.content.core.DataStore
    /* JADX INFO: renamed from: a */
    public Object mo28963a(Function2 function2, Continuation continuation) {
        CompletableDeferred completableDeferredM158361b = CompletableDeferredKt.m158361b(null, 1, null);
        this.actor.m28973e(new Message.Update(function2, completableDeferredM158361b, (State) this.downstreamFlow.getValue(), continuation.getContext()));
        return completableDeferredM158361b.mo158357d(continuation);
    }

    @Override // androidx.content.core.DataStore
    public Flow getData() {
        return this.data;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.FileOutputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.StringBuilder] */
    /* JADX INFO: renamed from: z */
    public final Object m28998z(Object obj, Continuation continuation) throws IOException {
        SingleProcessDataStore$writeData$1 singleProcessDataStore$writeData$1;
        ?? file;
        ?? fileOutputStream;
        SingleProcessDataStore<T> singleProcessDataStore;
        ?? r8;
        Throwable th;
        if (continuation instanceof SingleProcessDataStore$writeData$1) {
            singleProcessDataStore$writeData$1 = (SingleProcessDataStore$writeData$1) continuation;
            int i3 = singleProcessDataStore$writeData$1.f36501s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                singleProcessDataStore$writeData$1.f36501s = i3 - Integer.MIN_VALUE;
            } else {
                singleProcessDataStore$writeData$1 = new SingleProcessDataStore$writeData$1(this, continuation);
            }
        } else {
            singleProcessDataStore$writeData$1 = new SingleProcessDataStore$writeData$1(this, continuation);
        }
        Object obj2 = singleProcessDataStore$writeData$1.f36499q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = singleProcessDataStore$writeData$1.f36501s;
        ?? r3 = 1;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj2);
                m28988p(m28989q());
                file = new File(Intrinsics.m151753s(m28989q().getAbsolutePath(), this.SCRATCH_SUFFIX));
                try {
                    fileOutputStream = new FileOutputStream((File) file);
                    try {
                        Serializer serializer = this.serializer;
                        UncloseableOutputStream uncloseableOutputStream = new UncloseableOutputStream(fileOutputStream);
                        singleProcessDataStore$writeData$1.f36494l = this;
                        singleProcessDataStore$writeData$1.f36495m = file;
                        singleProcessDataStore$writeData$1.f36496n = fileOutputStream;
                        singleProcessDataStore$writeData$1.f36497o = null;
                        singleProcessDataStore$writeData$1.f36498p = fileOutputStream;
                        singleProcessDataStore$writeData$1.f36501s = 1;
                        if (serializer.writeTo(obj, uncloseableOutputStream, singleProcessDataStore$writeData$1) == objF) {
                            return objF;
                        }
                        singleProcessDataStore = this;
                        r3 = file;
                        r8 = fileOutputStream;
                        th = null;
                        fileOutputStream = fileOutputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = file;
                        throw th;
                    }
                } catch (IOException e3) {
                    e = e3;
                    if (file.exists()) {
                        file.delete();
                    }
                    throw e;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FileOutputStream fileOutputStream2 = (FileOutputStream) singleProcessDataStore$writeData$1.f36498p;
                th = (Throwable) singleProcessDataStore$writeData$1.f36497o;
                fileOutputStream = (Closeable) singleProcessDataStore$writeData$1.f36496n;
                r3 = (File) singleProcessDataStore$writeData$1.f36495m;
                singleProcessDataStore = (SingleProcessDataStore) singleProcessDataStore$writeData$1.f36494l;
                try {
                    ResultKt.m150695b(obj2);
                    fileOutputStream = fileOutputStream;
                    r3 = r3;
                    r8 = fileOutputStream2;
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.m151481a(fileOutputStream, th);
                        throw th4;
                    }
                }
            }
            r8.getFD().sync();
            Unit unit = Unit.f175455a;
            CloseableKt.m151481a(fileOutputStream, th);
            if (r3.renameTo(singleProcessDataStore.m28989q())) {
                return Unit.f175455a;
            }
            throw new IOException("Unable to rename " + r3 + ".This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
        } catch (IOException e4) {
            e = e4;
            file = r3;
            if (file.exists()) {
                file.delete();
            }
            throw e;
        }
    }
}
