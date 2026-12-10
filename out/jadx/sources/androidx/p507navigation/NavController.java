package androidx.p507navigation;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.core.app.TaskStackBuilder;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p507navigation.serialization.RouteSerializerKt;
import androidx.view.OnBackPressedCallback;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.SerializersKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000¶\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0016\u0018\u0000 Ô\u00012\u00020\u0001:\u0006\u008b\u0002\u008c\u0002\u008d\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJb\u0010\u0019\u001a\u00020\t*\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\t0\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJP\u0010\u001e\u001a\u00020\t*\n\u0012\u0006\b\u0001\u0012\u00020\r0\f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2#\b\u0002\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t0\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010#\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b#\u0010$J3\u0010'\u001a\u00020\u001c\"\b\b\u0000\u0010%*\u00020\u00012\u0006\u0010&\u001a\u00028\u00002\u0006\u0010\"\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b'\u0010(J'\u0010*\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020)2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010+J9\u0010.\u001a\u00020\u001c2\u0010\u0010,\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f0\u000e2\u0006\u0010-\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b.\u0010/J1\u00103\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u000e\b\u0002\u00102\u001a\b\u0012\u0004\u0012\u00020100H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u001cH\u0002¢\u0006\u0004\b7\u00108J\u0019\u0010;\u001a\u00020\t2\b\u0010:\u001a\u0004\u0018\u000109H\u0003¢\u0006\u0004\b;\u0010<J\u0019\u0010?\u001a\u0004\u0018\u00010)2\u0006\u0010>\u001a\u00020=H\u0002¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020A*\b\u0012\u0004\u0012\u00020\u000600H\u0002¢\u0006\u0004\bB\u0010CJ!\u0010D\u001a\u00020)\"\b\b\u0000\u0010%*\u00020\u00012\u0006\u0010&\u001a\u00028\u0000H\u0002¢\u0006\u0004\bD\u0010EJ5\u0010H\u001a\u00020\t2\u0006\u0010F\u001a\u00020\r2\b\u0010G\u001a\u0004\u0018\u0001092\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0003¢\u0006\u0004\bH\u0010IJ!\u0010J\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020\r2\b\u0010G\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0004\bJ\u0010KJ5\u0010M\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020 2\b\u0010G\u001a\u0004\u0018\u0001092\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\bM\u0010NJ;\u0010O\u001a\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\b\u0010G\u001a\u0004\u0018\u0001092\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\bO\u0010PJ%\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u000201\u0018\u000100H\u0002¢\u0006\u0004\bR\u0010SJ9\u0010V\u001a\u00020\t2\u0006\u0010F\u001a\u00020\r2\b\u0010T\u001a\u0004\u0018\u0001092\u0006\u0010\u0017\u001a\u00020\u00062\u000e\b\u0002\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0002¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020\tH\u0002¢\u0006\u0004\bX\u0010YJ\u0019\u0010Z\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u00020\t2\u0006\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020\t2\u0006\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b`\u0010_J\u000f\u0010a\u001a\u00020\u001cH\u0017¢\u0006\u0004\ba\u00108J!\u0010b\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001cH\u0017¢\u0006\u0004\bb\u0010cJ)\u0010d\u001a\u00020\u001c2\b\b\u0001\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0017¢\u0006\u0004\bd\u0010$J)\u0010e\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020)2\u0006\u0010\"\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\be\u0010+J%\u0010h\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00062\f\u0010g\u001a\b\u0012\u0004\u0012\u00020\t0fH\u0000¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\tH\u0000¢\u0006\u0004\bj\u0010YJ\u0015\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0000¢\u0006\u0004\bk\u0010lJ\u0019\u0010n\u001a\u00020\t2\b\b\u0001\u0010m\u001a\u00020 H\u0017¢\u0006\u0004\bn\u0010oJ#\u0010p\u001a\u00020\t2\b\b\u0001\u0010m\u001a\u00020 2\b\u0010:\u001a\u0004\u0018\u000109H\u0017¢\u0006\u0004\bp\u0010qJ!\u0010s\u001a\u00020\t2\u0006\u0010r\u001a\u00020A2\b\u0010:\u001a\u0004\u0018\u000109H\u0017¢\u0006\u0004\bs\u0010tJ\u0019\u0010w\u001a\u00020\u001c2\b\u0010v\u001a\u0004\u0018\u00010uH\u0017¢\u0006\u0004\bw\u0010xJ\u001b\u0010y\u001a\u0004\u0018\u00010\r2\b\b\u0001\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\by\u0010zJ'\u0010|\u001a\u0004\u0018\u00010\r*\u00020\r2\b\b\u0001\u0010!\u001a\u00020 2\u0006\u0010{\u001a\u00020\u001cH\u0007¢\u0006\u0004\b|\u0010}J\u0019\u0010\u007f\u001a\u00020\t2\b\b\u0001\u0010~\u001a\u00020 H\u0017¢\u0006\u0004\b\u007f\u0010oJ%\u0010\u0080\u0001\u001a\u00020\t2\b\b\u0001\u0010~\u001a\u00020 2\b\u0010G\u001a\u0004\u0018\u000109H\u0017¢\u0006\u0005\b\u0080\u0001\u0010qJ0\u0010\u0081\u0001\u001a\u00020\t2\b\b\u0001\u0010~\u001a\u00020 2\b\u0010G\u001a\u0004\u0018\u0001092\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J8\u0010%\u001a\u00020\t2\b\b\u0001\u0010~\u001a\u00020 2\b\u0010G\u001a\u0004\u0018\u0001092\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0005\b%\u0010\u0083\u0001J\u0014\u0010\u0084\u0001\u001a\u0004\u0018\u000109H\u0017¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001c\u0010\u0087\u0001\u001a\u00020\t2\t\u0010\u0086\u0001\u001a\u0004\u0018\u000109H\u0017¢\u0006\u0005\b\u0087\u0001\u0010<J\u001c\u0010\u008a\u0001\u001a\u00020\t2\b\u0010\u0089\u0001\u001a\u00030\u0088\u0001H\u0017¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u001c\u0010\u008e\u0001\u001a\u00020\t2\b\u0010\u008d\u0001\u001a\u00030\u008c\u0001H\u0017¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u001c\u0010\u0090\u0001\u001a\u00020\u00062\b\b\u0001\u0010!\u001a\u00020 H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0018\u0010\u0092\u0001\u001a\u00020\u00062\u0006\u0010&\u001a\u00020)¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001b\u0010¢\u0001\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¥\u0001\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R#\u0010ª\u0001\u001a\f\u0012\u0005\u0012\u00030§\u0001\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0018\u0010¬\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b«\u0001\u0010dR\u001d\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R$\u0010³\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R,\u0010¹\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0´\u00018GX\u0087\u0004¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001R$\u0010»\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010²\u0001R)\u0010¾\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0´\u00018\u0006¢\u0006\u0010\n\u0006\b¼\u0001\u0010¶\u0001\u001a\u0006\b½\u0001\u0010¸\u0001R$\u0010Â\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R%\u0010Å\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030Ã\u00010¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÄ\u0001\u0010Á\u0001R&\u0010Ç\u0001\u001a\u0011\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010)0¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Á\u0001R)\u0010È\u0001\u001a\u0015\u0012\u0004\u0012\u00020)\u0012\n\u0012\b\u0012\u0004\u0012\u000201000¿\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bV\u0010Á\u0001R\u001c\u0010Ë\u0001\u001a\u0005\u0018\u00010\u0088\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u001b\u0010Î\u0001\u001a\u0005\u0018\u00010Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010Í\u0001R\u001d\u0010Ñ\u0001\u001a\t\u0012\u0004\u0012\u00020\\0Ï\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b5\u0010Ð\u0001R)\u0010Ø\u0001\u001a\u00030Ò\u00018@@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b7\u0010Ó\u0001\u001a\u0006\bÔ\u0001\u0010Õ\u0001\"\u0006\bÖ\u0001\u0010×\u0001R\u0017\u0010Û\u0001\u001a\u00030Ù\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b.\u0010Ú\u0001R\u0017\u0010Þ\u0001\u001a\u00030Ü\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bO\u0010Ý\u0001R\u0017\u0010ß\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010dR\u0019\u0010â\u0001\u001a\u00030à\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b|\u0010á\u0001R0\u0010ä\u0001\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\u0012\t\u0012\u00070ã\u0001R\u00020\u00000¿\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b?\u0010Á\u0001R5\u0010æ\u0001\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bD\u0010å\u0001R6\u0010ç\u0001\u001a\u001f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010å\u0001R$\u0010è\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001c0¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010Á\u0001R\u0019\u0010ê\u0001\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010é\u0001R\u001e\u0010î\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060ë\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010í\u0001R!\u0010ò\u0001\u001a\u00030\u009c\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bï\u0001\u0010ð\u0001\u001a\u0006\bé\u0001\u0010ñ\u0001R\u001e\u0010ö\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R#\u0010ü\u0001\u001a\t\u0012\u0004\u0012\u00020\u00060÷\u00018\u0006¢\u0006\u0010\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001R\u0017\u0010þ\u0001\u001a\u00020 8BX\u0082\u0004¢\u0006\b\u001a\u0006\bô\u0001\u0010ý\u0001R(\u0010r\u001a\u00020A2\u0006\u0010r\u001a\u00020A8W@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\bø\u0001\u0010ÿ\u0001\"\u0006\b\u0080\u0002\u0010\u0081\u0002R,\u0010\u0082\u0002\u001a\u00030à\u00012\b\u0010\u0082\u0002\u001a\u00030à\u00018V@WX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002\"\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0019\u0010\u0088\u0002\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\b\u001a\u0006\bï\u0001\u0010\u0087\u0002R\u0019\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\b\u001a\u0006\bì\u0001\u0010\u0089\u0002¨\u0006\u008e\u0002"}, m150671d2 = {"Landroidx/navigation/NavController;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/navigation/NavBackStackEntry;", "child", "parent", "", "P", "(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavBackStackEntry;)V", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "", "entries", "Landroidx/navigation/NavOptions;", "navOptions", "Landroidx/navigation/Navigator$Extras;", "navigatorExtras", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "backStackEntry", "handler", "V", "(Landroidx/navigation/Navigator;Ljava/util/List;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;Lkotlin/jvm/functions/Function1;)V", "popUpTo", "", "saveState", "d0", "(Landroidx/navigation/Navigator;Landroidx/navigation/NavBackStackEntry;ZLkotlin/jvm/functions/Function1;)V", "", "destinationId", "inclusive", "e0", "(IZZ)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "route", "f0", "(Ljava/lang/Object;ZZ)Z", "", "g0", "(Ljava/lang/String;ZZ)Z", "popOperations", "foundDestination", "u", "(Ljava/util/List;Landroidx/navigation/NavDestination;ZZ)Z", "Lkotlin/collections/ArrayDeque;", "Landroidx/navigation/NavBackStackEntryState;", "savedState", "i0", "(Landroidx/navigation/NavBackStackEntry;ZLkotlin/collections/ArrayDeque;)V", "s", "(I)Z", "t", "()Z", "Landroid/os/Bundle;", "startDestinationArgs", "W", "(Landroid/os/Bundle;)V", "", "deepLink", "y", "([I)Ljava/lang/String;", "Landroidx/navigation/NavGraph;", "K", "(Lkotlin/collections/ArrayDeque;)Landroidx/navigation/NavGraph;", "z", "(Ljava/lang/Object;)Ljava/lang/String;", "node", "args", "U", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "N", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;)Z", "id", "n0", "(ILandroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Z", "v", "(Ljava/util/List;Landroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)Z", "backStackState", "M", "(Lkotlin/collections/ArrayDeque;)Ljava/util/List;", "finalArgs", "restoredEntries", TtmlNode.TAG_P, "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;Landroidx/navigation/NavBackStackEntry;Ljava/util/List;)V", "w0", "()V", "u0", "(Landroidx/navigation/NavBackStackEntry;)Landroidx/navigation/NavBackStackEntry;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "r", "(Landroidx/navigation/NavController$OnDestinationChangedListener;)V", "l0", "X", "Y", "(IZ)Z", "Z", "a0", "Lkotlin/Function0;", "onComplete", "c0", "(Landroidx/navigation/NavBackStackEntry;Lkotlin/jvm/functions/Function0;)V", "v0", "k0", "()Ljava/util/List;", "graphResId", "p0", "(I)V", "q0", "(ILandroid/os/Bundle;)V", "graph", "r0", "(Landroidx/navigation/NavGraph;Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "L", "(Landroid/content/Intent;)Z", "w", "(I)Landroidx/navigation/NavDestination;", "searchChildren", "x", "(Landroidx/navigation/NavDestination;IZ)Landroidx/navigation/NavDestination;", "resId", "Q", "R", "S", "(ILandroid/os/Bundle;Landroidx/navigation/NavOptions;)V", "(ILandroid/os/Bundle;Landroidx/navigation/NavOptions;Landroidx/navigation/Navigator$Extras;)V", "o0", "()Landroid/os/Bundle;", "navState", "m0", "Landroidx/lifecycle/LifecycleOwner;", "owner", "s0", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "t0", "(Landroidx/lifecycle/ViewModelStore;)V", "A", "(I)Landroidx/navigation/NavBackStackEntry;", "B", "(Ljava/lang/String;)Landroidx/navigation/NavBackStackEntry;", "a", "Landroid/content/Context;", "C", "()Landroid/content/Context;", "Landroid/app/Activity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/app/Activity;", "activity", "Landroidx/navigation/NavInflater;", "c", "Landroidx/navigation/NavInflater;", "inflater", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/navigation/NavGraph;", "_graph", "e", "Landroid/os/Bundle;", "navigatorStateToRestore", "", "Landroid/os/Parcelable;", "f", "[Landroid/os/Parcelable;", "backStackToRestore", "g", "deepLinkHandled", "h", "Lkotlin/collections/ArrayDeque;", "backQueue", "Lkotlinx/coroutines/flow/MutableStateFlow;", "i", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_currentBackStack", "Lkotlinx/coroutines/flow/StateFlow;", "j", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentBackStack", "()Lkotlinx/coroutines/flow/StateFlow;", "currentBackStack", CampaignEx.JSON_KEY_AD_K, "_visibleEntries", "l", "getVisibleEntries", "visibleEntries", "", "m", "Ljava/util/Map;", "childToParentEntries", "Ljava/util/concurrent/atomic/AtomicInteger;", C13832nb.f102296q, "parentToChildCount", "o", "backStackMap", "backStackStates", CampaignEx.JSON_KEY_AD_Q, "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/navigation/NavControllerViewModel;", "Landroidx/navigation/NavControllerViewModel;", "viewModel", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onDestinationChangedListeners", "Landroidx/lifecycle/Lifecycle$State;", "Landroidx/lifecycle/Lifecycle$State;", "H", "()Landroidx/lifecycle/Lifecycle$State;", "setHostLifecycleState$navigation_runtime_release", "(Landroidx/lifecycle/Lifecycle$State;)V", "hostLifecycleState", "Landroidx/lifecycle/LifecycleObserver;", "Landroidx/lifecycle/LifecycleObserver;", "lifecycleObserver", "Landroidx/activity/OnBackPressedCallback;", "Landroidx/activity/OnBackPressedCallback;", "onBackPressedCallback", "enableOnBackPressedCallback", "Landroidx/navigation/NavigatorProvider;", "Landroidx/navigation/NavigatorProvider;", "_navigatorProvider", "Landroidx/navigation/NavController$NavControllerNavigatorState;", "navigatorState", "Lkotlin/jvm/functions/Function1;", "addToBackStackHandler", "popFromBackStackHandler", "entrySavedState", "I", "dispatchReentrantCount", "", "D", "Ljava/util/List;", "backStackEntriesToDispatch", "E", "Lkotlin/Lazy;", "()Landroidx/navigation/NavInflater;", "navInflater", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "F", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_currentBackStackEntryFlow", "Lkotlinx/coroutines/flow/Flow;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lkotlinx/coroutines/flow/Flow;", "getCurrentBackStackEntryFlow", "()Lkotlinx/coroutines/flow/Flow;", "currentBackStackEntryFlow", "()I", "destinationCountOnBackStack", "()Landroidx/navigation/NavGraph;", "setGraph", "(Landroidx/navigation/NavGraph;)V", "navigatorProvider", "J", "()Landroidx/navigation/NavigatorProvider;", "setNavigatorProvider", "(Landroidx/navigation/NavigatorProvider;)V", "()Landroidx/navigation/NavDestination;", "currentDestination", "()Landroidx/navigation/NavBackStackEntry;", "currentBackStackEntry", "Companion", "NavControllerNavigatorState", "OnDestinationChangedListener", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class NavController {

    /* JADX INFO: renamed from: I */
    private static boolean f45696I = true;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Function1 popFromBackStackHandler;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Map entrySavedState;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int dispatchReentrantCount;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final List backStackEntriesToDispatch;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Lazy navInflater;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final MutableSharedFlow _currentBackStackEntryFlow;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final Flow currentBackStackEntryFlow;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Activity activity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private NavInflater inflater;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private NavGraph _graph;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Bundle navigatorStateToRestore;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Parcelable[] backStackToRestore;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean deepLinkHandled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ArrayDeque backQueue;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final MutableStateFlow _currentBackStack;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final StateFlow currentBackStack;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableStateFlow _visibleEntries;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final StateFlow visibleEntries;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Map childToParentEntries;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Map parentToChildCount;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Map backStackMap;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Map backStackStates;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private LifecycleOwner lifecycleOwner;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private NavControllerViewModel viewModel;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final CopyOnWriteArrayList onDestinationChangedListeners;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private Lifecycle.State hostLifecycleState;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final LifecycleObserver lifecycleObserver;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final OnBackPressedCallback onBackPressedCallback;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private boolean enableOnBackPressedCallback;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private NavigatorProvider _navigatorProvider;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Map navigatorState;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private Function1 addToBackStackHandler;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\u000bJ!\u0010\u0010\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u000bJ\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u000bR\u001f\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m150671d2 = {"Landroidx/navigation/NavController$NavControllerNavigatorState;", "Landroidx/navigation/NavigatorState;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/NavDestination;", "navigator", "<init>", "(Landroidx/navigation/NavController;Landroidx/navigation/Navigator;)V", "Landroidx/navigation/NavBackStackEntry;", "backStackEntry", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/navigation/NavBackStackEntry;)V", "o", "destination", "Landroid/os/Bundle;", "arguments", "a", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;)Landroidx/navigation/NavBackStackEntry;", "popUpTo", "", "saveState", "h", "(Landroidx/navigation/NavBackStackEntry;Z)V", "i", "entry", "e", "j", "g", "Landroidx/navigation/Navigator;", "getNavigator", "()Landroidx/navigation/Navigator;", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    final class NavControllerNavigatorState extends NavigatorState {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final Navigator navigator;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ NavController f45731h;

        public NavControllerNavigatorState(NavController navController, Navigator navigator) {
            Intrinsics.m151744j(navigator, "navigator");
            this.f45731h = navController;
            this.navigator = navigator;
        }

        @Override // androidx.p507navigation.NavigatorState
        /* JADX INFO: renamed from: a */
        public NavBackStackEntry mo38651a(NavDestination destination, Bundle arguments) {
            Intrinsics.m151744j(destination, "destination");
            return NavBackStackEntry.Companion.m38565b(NavBackStackEntry.INSTANCE, this.f45731h.getContext(), destination, arguments, this.f45731h.m38623H(), this.f45731h.viewModel, null, null, 96, null);
        }

        @Override // androidx.p507navigation.NavigatorState
        /* JADX INFO: renamed from: e */
        public void mo38652e(NavBackStackEntry entry) {
            NavControllerViewModel navControllerViewModel;
            Intrinsics.m151744j(entry, "entry");
            boolean zM151739e = Intrinsics.m151739e(this.f45731h.entrySavedState.get(entry), Boolean.TRUE);
            super.mo38652e(entry);
            this.f45731h.entrySavedState.remove(entry);
            if (this.f45731h.backQueue.contains(entry)) {
                if (getIsNavigating()) {
                    return;
                }
                this.f45731h.m38647v0();
                this.f45731h._currentBackStack.mo159240c(CollectionsKt.m151143r1(this.f45731h.backQueue));
                this.f45731h._visibleEntries.mo159240c(this.f45731h.m38636k0());
                return;
            }
            this.f45731h.m38646u0(entry);
            if (entry.getLifecycle().getState().m31339b(Lifecycle.State.CREATED)) {
                entry.m38563k(Lifecycle.State.DESTROYED);
            }
            ArrayDeque arrayDeque = this.f45731h.backQueue;
            if (!(arrayDeque instanceof Collection) || !arrayDeque.isEmpty()) {
                Iterator<E> it = arrayDeque.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m151739e(((NavBackStackEntry) it.next()).getId(), entry.getId())) {
                    }
                }
                if (!zM151739e && (navControllerViewModel = this.f45731h.viewModel) != null) {
                    navControllerViewModel.m38679h(entry.getId());
                }
            } else if (!zM151739e) {
                navControllerViewModel.m38679h(entry.getId());
            }
            this.f45731h.m38647v0();
            this.f45731h._visibleEntries.mo159240c(this.f45731h.m38636k0());
        }

        @Override // androidx.p507navigation.NavigatorState
        /* JADX INFO: renamed from: h */
        public void mo38653h(final NavBackStackEntry popUpTo, final boolean saveState) {
            Intrinsics.m151744j(popUpTo, "popUpTo");
            Navigator navigatorMo38733d = this.f45731h._navigatorProvider.mo38733d(popUpTo.getDestination().getNavigatorName());
            this.f45731h.entrySavedState.put(popUpTo, Boolean.valueOf(saveState));
            if (!Intrinsics.m151739e(navigatorMo38733d, this.navigator)) {
                Object obj = this.f45731h.navigatorState.get(navigatorMo38733d);
                Intrinsics.m151741g(obj);
                ((NavControllerNavigatorState) obj).mo38653h(popUpTo, saveState);
            } else {
                Function1 function1 = this.f45731h.popFromBackStackHandler;
                if (function1 == null) {
                    this.f45731h.m38635c0(popUpTo, new Function0<Unit>() { // from class: androidx.navigation.NavController$NavControllerNavigatorState$pop$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168298invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168298invoke() {
                            super/*androidx.navigation.NavigatorState*/.mo38653h(popUpTo, saveState);
                        }
                    });
                } else {
                    function1.invoke(popUpTo);
                    super.mo38653h(popUpTo, saveState);
                }
            }
        }

        @Override // androidx.p507navigation.NavigatorState
        /* JADX INFO: renamed from: i */
        public void mo38654i(NavBackStackEntry popUpTo, boolean saveState) {
            Intrinsics.m151744j(popUpTo, "popUpTo");
            super.mo38654i(popUpTo, saveState);
        }

        @Override // androidx.p507navigation.NavigatorState
        /* JADX INFO: renamed from: j */
        public void mo38655j(NavBackStackEntry entry) {
            Intrinsics.m151744j(entry, "entry");
            super.mo38655j(entry);
            if (!this.f45731h.backQueue.contains(entry)) {
                throw new IllegalStateException("Cannot transition entry that is not in the back stack");
            }
            entry.m38563k(Lifecycle.State.STARTED);
        }

        @Override // androidx.p507navigation.NavigatorState
        /* JADX INFO: renamed from: k */
        public void mo38656k(NavBackStackEntry backStackEntry) {
            Intrinsics.m151744j(backStackEntry, "backStackEntry");
            Navigator navigatorMo38733d = this.f45731h._navigatorProvider.mo38733d(backStackEntry.getDestination().getNavigatorName());
            if (!Intrinsics.m151739e(navigatorMo38733d, this.navigator)) {
                Object obj = this.f45731h.navigatorState.get(navigatorMo38733d);
                if (obj != null) {
                    ((NavControllerNavigatorState) obj).mo38656k(backStackEntry);
                    return;
                }
                throw new IllegalStateException(("NavigatorBackStack for " + backStackEntry.getDestination().getNavigatorName() + " should already be created").toString());
            }
            Function1 function1 = this.f45731h.addToBackStackHandler;
            if (function1 != null) {
                function1.invoke(backStackEntry);
                m38657o(backStackEntry);
                return;
            }
            Log.i("NavController", "Ignoring add of destination " + backStackEntry.getDestination() + " outside of the call to navigate(). ");
        }

        /* JADX INFO: renamed from: o */
        public final void m38657o(NavBackStackEntry backStackEntry) {
            Intrinsics.m151744j(backStackEntry, "backStackEntry");
            super.mo38656k(backStackEntry);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&¢\u0006\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m150671d2 = {"Landroidx/navigation/NavController$OnDestinationChangedListener;", "", "Landroidx/navigation/NavController;", "controller", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "arguments", "", "a", "(Landroidx/navigation/NavController;Landroidx/navigation/NavDestination;Landroid/os/Bundle;)V", "navigation-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public interface OnDestinationChangedListener {
        /* JADX INFO: renamed from: a */
        void mo38658a(NavController controller, NavDestination destination, Bundle arguments);
    }

    public NavController(Context context) {
        Intrinsics.m151744j(context, "context");
        this.context = context;
        for (Object obj : SequencesKt.m157785i(context, new Function1<Context, Context>() { // from class: androidx.navigation.NavController$activity$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Context invoke(Context it) {
                Intrinsics.m151744j(it, "it");
                if (it instanceof ContextWrapper) {
                    return ((ContextWrapper) it).getBaseContext();
                }
                return null;
            }
        })) {
            if (((Context) obj) instanceof Activity) {
                this.activity = (Activity) obj;
                this.backQueue = new ArrayDeque();
                MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(CollectionsKt.m151042n());
                this._currentBackStack = mutableStateFlowM159308a;
                this.currentBackStack = FlowKt.m159099c(mutableStateFlowM159308a);
                MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(CollectionsKt.m151042n());
                this._visibleEntries = mutableStateFlowM159308a2;
                this.visibleEntries = FlowKt.m159099c(mutableStateFlowM159308a2);
                this.childToParentEntries = new LinkedHashMap();
                this.parentToChildCount = new LinkedHashMap();
                this.backStackMap = new LinkedHashMap();
                this.backStackStates = new LinkedHashMap();
                this.onDestinationChangedListeners = new CopyOnWriteArrayList();
                this.hostLifecycleState = Lifecycle.State.INITIALIZED;
                this.lifecycleObserver = new LifecycleEventObserver() { // from class: androidx.navigation.a
                    @Override // androidx.p504lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        NavController.m38579O(this.f45969b, lifecycleOwner, event);
                    }
                };
                this.onBackPressedCallback = new OnBackPressedCallback() { // from class: androidx.navigation.NavController$onBackPressedCallback$1
                    {
                        super(false);
                    }

                    @Override // androidx.view.OnBackPressedCallback
                    /* JADX INFO: renamed from: g */
                    public void mo292g() {
                        this.f45762d.m38631X();
                    }
                };
                this.enableOnBackPressedCallback = true;
                this._navigatorProvider = new NavigatorProvider();
                this.navigatorState = new LinkedHashMap();
                this.entrySavedState = new LinkedHashMap();
                NavigatorProvider navigatorProvider = this._navigatorProvider;
                navigatorProvider.m38988b(new NavGraphNavigator(navigatorProvider));
                this._navigatorProvider.m38988b(new ActivityNavigator(this.context));
                this.backStackEntriesToDispatch = new ArrayList();
                this.navInflater = LazyKt.m150666b(new Function0<NavInflater>() { // from class: androidx.navigation.NavController$navInflater$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final NavInflater invoke() {
                        NavInflater navInflater = this.f45756g.inflater;
                        return navInflater == null ? new NavInflater(this.f45756g.getContext(), this.f45756g._navigatorProvider) : navInflater;
                    }
                });
                MutableSharedFlow mutableSharedFlowM159283b = SharedFlowKt.m159283b(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
                this._currentBackStackEntryFlow = mutableSharedFlowM159283b;
                this.currentBackStackEntryFlow = FlowKt.m159097b(mutableSharedFlowM159283b);
            }
        }
        obj = null;
        this.activity = (Activity) obj;
        this.backQueue = new ArrayDeque();
        MutableStateFlow mutableStateFlowM159308a3 = StateFlowKt.m159308a(CollectionsKt.m151042n());
        this._currentBackStack = mutableStateFlowM159308a3;
        this.currentBackStack = FlowKt.m159099c(mutableStateFlowM159308a3);
        MutableStateFlow mutableStateFlowM159308a4 = StateFlowKt.m159308a(CollectionsKt.m151042n());
        this._visibleEntries = mutableStateFlowM159308a4;
        this.visibleEntries = FlowKt.m159099c(mutableStateFlowM159308a4);
        this.childToParentEntries = new LinkedHashMap();
        this.parentToChildCount = new LinkedHashMap();
        this.backStackMap = new LinkedHashMap();
        this.backStackStates = new LinkedHashMap();
        this.onDestinationChangedListeners = new CopyOnWriteArrayList();
        this.hostLifecycleState = Lifecycle.State.INITIALIZED;
        this.lifecycleObserver = new LifecycleEventObserver() { // from class: androidx.navigation.a
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                NavController.m38579O(this.f45969b, lifecycleOwner, event);
            }
        };
        this.onBackPressedCallback = new OnBackPressedCallback() { // from class: androidx.navigation.NavController$onBackPressedCallback$1
            {
                super(false);
            }

            @Override // androidx.view.OnBackPressedCallback
            /* JADX INFO: renamed from: g */
            public void mo292g() {
                this.f45762d.m38631X();
            }
        };
        this.enableOnBackPressedCallback = true;
        this._navigatorProvider = new NavigatorProvider();
        this.navigatorState = new LinkedHashMap();
        this.entrySavedState = new LinkedHashMap();
        NavigatorProvider navigatorProvider2 = this._navigatorProvider;
        navigatorProvider2.m38988b(new NavGraphNavigator(navigatorProvider2));
        this._navigatorProvider.m38988b(new ActivityNavigator(this.context));
        this.backStackEntriesToDispatch = new ArrayList();
        this.navInflater = LazyKt.m150666b(new Function0<NavInflater>() { // from class: androidx.navigation.NavController$navInflater$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final NavInflater invoke() {
                NavInflater navInflater = this.f45756g.inflater;
                return navInflater == null ? new NavInflater(this.f45756g.getContext(), this.f45756g._navigatorProvider) : navInflater;
            }
        });
        MutableSharedFlow mutableSharedFlowM159283b2 = SharedFlowKt.m159283b(1, 0, BufferOverflow.DROP_OLDEST, 2, null);
        this._currentBackStackEntryFlow = mutableSharedFlowM159283b2;
        this.currentBackStackEntryFlow = FlowKt.m159097b(mutableSharedFlowM159283b2);
    }

    /* JADX INFO: renamed from: F */
    private final int m38575F() {
        ArrayDeque arrayDeque = this.backQueue;
        int i3 = 0;
        if (!(arrayDeque instanceof Collection) || !arrayDeque.isEmpty()) {
            Iterator<E> it = arrayDeque.iterator();
            while (it.hasNext()) {
                if (!(((NavBackStackEntry) it.next()).getDestination() instanceof NavGraph) && (i3 = i3 + 1) < 0) {
                    CollectionsKt.m151051w();
                }
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: K */
    private final NavGraph m38576K(ArrayDeque arrayDeque) {
        NavDestination destination;
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) arrayDeque.m150838o();
        if (navBackStackEntry == null || (destination = navBackStackEntry.getDestination()) == null) {
            destination = this._graph;
            Intrinsics.m151741g(destination);
        }
        if (destination instanceof NavGraph) {
            return (NavGraph) destination;
        }
        NavGraph parent = destination.getParent();
        Intrinsics.m151741g(parent);
        return parent;
    }

    /* JADX INFO: renamed from: M */
    private final List m38577M(ArrayDeque backStackState) {
        NavDestination navDestinationM38622G;
        ArrayList arrayList = new ArrayList();
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.backQueue.m150838o();
        if (navBackStackEntry == null || (navDestinationM38622G = navBackStackEntry.getDestination()) == null) {
            navDestinationM38622G = m38622G();
        }
        if (backStackState != null) {
            Iterator<E> it = backStackState.iterator();
            while (it.hasNext()) {
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) it.next();
                NavDestination navDestinationM38649x = m38649x(navDestinationM38622G, navBackStackEntryState.getDestinationId(), true);
                if (navDestinationM38649x == null) {
                    throw new IllegalStateException(("Restore State failed: destination " + NavDestination.INSTANCE.m38764b(this.context, navBackStackEntryState.getDestinationId()) + " cannot be found from the current destination " + navDestinationM38622G).toString());
                }
                arrayList.add(navBackStackEntryState.m38572e(this.context, navDestinationM38649x, m38623H(), this.viewModel));
                navDestinationM38622G = navDestinationM38649x;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: N */
    private final boolean m38578N(NavDestination node, Bundle args) {
        int iNextIndex;
        NavDestination destination;
        NavBackStackEntry navBackStackEntryM38620D = m38620D();
        ArrayDeque arrayDeque = this.backQueue;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            if (((NavBackStackEntry) listIterator.previous()).getDestination() == node) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex == -1) {
            return false;
        }
        if (node instanceof NavGraph) {
            List listO = SequencesKt.m157807O(SequencesKt.m157796D(NavGraph.INSTANCE.m38788a((NavGraph) node), new Function1<NavDestination, Integer>() { // from class: androidx.navigation.NavController$launchSingleTopInternal$childHierarchyId$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(NavDestination it) {
                    Intrinsics.m151744j(it, "it");
                    return Integer.valueOf(it.getId());
                }
            }));
            if (this.backQueue.size() - iNextIndex != listO.size()) {
                return false;
            }
            ArrayDeque arrayDeque2 = this.backQueue;
            Iterable iterableSubList = arrayDeque2.subList(iNextIndex, arrayDeque2.size());
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterableSubList, 10));
            Iterator it = iterableSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((NavBackStackEntry) it.next()).getDestination().getId()));
            }
            if (!Intrinsics.m151739e(arrayList, listO)) {
                return false;
            }
        } else if (navBackStackEntryM38620D == null || (destination = navBackStackEntryM38620D.getDestination()) == null || node.getId() != destination.getId()) {
            return false;
        }
        ArrayDeque<NavBackStackEntry> arrayDeque3 = new ArrayDeque();
        while (CollectionsKt.m151044p(this.backQueue) >= iNextIndex) {
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) CollectionsKt.m151071P(this.backQueue);
            m38646u0(navBackStackEntry);
            arrayDeque3.addFirst(new NavBackStackEntry(navBackStackEntry, navBackStackEntry.getDestination().m38750f(args)));
        }
        for (NavBackStackEntry navBackStackEntry2 : arrayDeque3) {
            NavGraph parent = navBackStackEntry2.getDestination().getParent();
            if (parent != null) {
                m38580P(navBackStackEntry2, m38617A(parent.getId()));
            }
            this.backQueue.add(navBackStackEntry2);
        }
        for (NavBackStackEntry navBackStackEntry3 : arrayDeque3) {
            this._navigatorProvider.mo38733d(navBackStackEntry3.getDestination().getNavigatorName()).mo38981g(navBackStackEntry3);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final void m38579O(NavController this$0, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(lifecycleOwner, "<anonymous parameter 0>");
        Intrinsics.m151744j(event, "event");
        this$0.hostLifecycleState = event.m31334c();
        if (this$0._graph != null) {
            Iterator<E> it = this$0.backQueue.iterator();
            while (it.hasNext()) {
                ((NavBackStackEntry) it.next()).m38560h(event);
            }
        }
    }

    /* JADX INFO: renamed from: P */
    private final void m38580P(NavBackStackEntry child, NavBackStackEntry parent) {
        this.childToParentEntries.put(child, parent);
        if (this.parentToChildCount.get(parent) == null) {
            this.parentToChildCount.put(parent, new AtomicInteger(0));
        }
        Object obj = this.parentToChildCount.get(parent);
        Intrinsics.m151741g(obj);
        ((AtomicInteger) obj).incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0098  */
    /* JADX INFO: renamed from: U */
    private final void m38581U(final NavDestination node, Bundle args, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        boolean z2;
        boolean z3;
        boolean zM38591e0;
        Iterator it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((NavControllerNavigatorState) it.next()).m38999m(true);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (navOptions == null) {
            z2 = false;
        } else {
            if (navOptions.getPopUpToRoute() != null) {
                String popUpToRoute = navOptions.getPopUpToRoute();
                Intrinsics.m151741g(popUpToRoute);
                zM38591e0 = m38595g0(popUpToRoute, navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else if (navOptions.getPopUpToRouteClass() != null) {
                KClass popUpToRouteClass = navOptions.getPopUpToRouteClass();
                Intrinsics.m151741g(popUpToRouteClass);
                zM38591e0 = m38591e0(RouteSerializerKt.m39156e(SerializersKt.m159855b(popUpToRouteClass)), navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else if (navOptions.getPopUpToRouteObject() != null) {
                Object popUpToRouteObject = navOptions.getPopUpToRouteObject();
                Intrinsics.m151741g(popUpToRouteObject);
                zM38591e0 = m38593f0(popUpToRouteObject, navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else if (navOptions.getPopUpToId() != -1) {
                zM38591e0 = m38591e0(navOptions.getPopUpToId(), navOptions.getPopUpToInclusive(), navOptions.getPopUpToSaveState());
            } else {
                z2 = false;
            }
            z2 = zM38591e0;
        }
        final Bundle bundleM38750f = node.m38750f(args);
        if (navOptions != null && navOptions.getRestoreState() && this.backStackMap.containsKey(Integer.valueOf(node.getId()))) {
            booleanRef.f175962b = m38606n0(node.getId(), bundleM38750f, navOptions, navigatorExtras);
            z3 = false;
        } else {
            z3 = navOptions != null && navOptions.getSingleTop() && m38578N(node, args);
            if (!z3) {
                m38582V(this._navigatorProvider.mo38733d(node.getNavigatorName()), CollectionsKt.m151033e(NavBackStackEntry.Companion.m38565b(NavBackStackEntry.INSTANCE, this.context, node, bundleM38750f, m38623H(), this.viewModel, null, null, 96, null)), navOptions, navigatorExtras, new Function1<NavBackStackEntry, Unit>() { // from class: androidx.navigation.NavController$navigate$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m38672b(NavBackStackEntry it2) {
                        Intrinsics.m151744j(it2, "it");
                        booleanRef.f175962b = true;
                        NavController.m38609q(this, node, bundleM38750f, it2, null, 8, null);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m38672b((NavBackStackEntry) obj);
                        return Unit.f175455a;
                    }
                });
            }
        }
        m38614w0();
        Iterator it2 = this.navigatorState.values().iterator();
        while (it2.hasNext()) {
            ((NavControllerNavigatorState) it2.next()).m38999m(false);
        }
        if (z2 || booleanRef.f175962b || z3) {
            m38611t();
        } else {
            m38647v0();
        }
    }

    /* JADX INFO: renamed from: V */
    private final void m38582V(Navigator navigator, List list, NavOptions navOptions, Navigator.Extras extras, Function1 function1) {
        this.addToBackStackHandler = function1;
        navigator.mo38796e(list, navOptions, extras);
        this.addToBackStackHandler = null;
    }

    /* JADX INFO: renamed from: W */
    private final void m38583W(Bundle startDestinationArgs) {
        Activity activity;
        ArrayList<String> stringArrayList;
        Bundle bundle = this.navigatorStateToRestore;
        if (bundle != null && (stringArrayList = bundle.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            for (String name : stringArrayList) {
                NavigatorProvider navigatorProvider = this._navigatorProvider;
                Intrinsics.m151743i(name, "name");
                Navigator navigatorMo38733d = navigatorProvider.mo38733d(name);
                Bundle bundle2 = bundle.getBundle(name);
                if (bundle2 != null) {
                    navigatorMo38733d.mo38982h(bundle2);
                }
            }
        }
        Parcelable[] parcelableArr = this.backStackToRestore;
        if (parcelableArr != null) {
            for (Parcelable parcelable : parcelableArr) {
                Intrinsics.m151742h(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) parcelable;
                NavDestination navDestinationM38648w = m38648w(navBackStackEntryState.getDestinationId());
                if (navDestinationM38648w == null) {
                    throw new IllegalStateException("Restoring the Navigation back stack failed: destination " + NavDestination.INSTANCE.m38764b(this.context, navBackStackEntryState.getDestinationId()) + " cannot be found from the current destination " + m38621E());
                }
                NavBackStackEntry navBackStackEntryM38572e = navBackStackEntryState.m38572e(this.context, navDestinationM38648w, m38623H(), this.viewModel);
                Navigator navigatorMo38733d2 = this._navigatorProvider.mo38733d(navDestinationM38648w.getNavigatorName());
                Map map = this.navigatorState;
                Object navControllerNavigatorState = map.get(navigatorMo38733d2);
                if (navControllerNavigatorState == null) {
                    navControllerNavigatorState = new NavControllerNavigatorState(this, navigatorMo38733d2);
                    map.put(navigatorMo38733d2, navControllerNavigatorState);
                }
                this.backQueue.add(navBackStackEntryM38572e);
                ((NavControllerNavigatorState) navControllerNavigatorState).m38657o(navBackStackEntryM38572e);
                NavGraph parent = navBackStackEntryM38572e.getDestination().getParent();
                if (parent != null) {
                    m38580P(navBackStackEntryM38572e, m38617A(parent.getId()));
                }
            }
            m38614w0();
            this.backStackToRestore = null;
        }
        Collection collectionValues = this._navigatorProvider.m38990e().values();
        ArrayList<Navigator> arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!((Navigator) obj).getIsAttached()) {
                arrayList.add(obj);
            }
        }
        for (Navigator navigator : arrayList) {
            Map map2 = this.navigatorState;
            Object navControllerNavigatorState2 = map2.get(navigator);
            if (navControllerNavigatorState2 == null) {
                navControllerNavigatorState2 = new NavControllerNavigatorState(this, navigator);
                map2.put(navigator, navControllerNavigatorState2);
            }
            navigator.mo38980f((NavControllerNavigatorState) navControllerNavigatorState2);
        }
        if (this._graph == null || !this.backQueue.isEmpty()) {
            m38611t();
            return;
        }
        if (!this.deepLinkHandled && (activity = this.activity) != null) {
            Intrinsics.m151741g(activity);
            if (m38626L(activity.getIntent())) {
                return;
            }
        }
        NavGraph navGraph = this._graph;
        Intrinsics.m151741g(navGraph);
        m38581U(navGraph, startDestinationArgs, null, null);
    }

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ boolean m38586b0(NavController navController, String str, boolean z2, boolean z3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStack");
        }
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        return navController.m38634a0(str, z2, z3);
    }

    /* JADX INFO: renamed from: d0 */
    private final void m38589d0(Navigator navigator, NavBackStackEntry navBackStackEntry, boolean z2, Function1 function1) {
        this.popFromBackStackHandler = function1;
        navigator.mo38984j(navBackStackEntry, z2);
        this.popFromBackStackHandler = null;
    }

    /* JADX INFO: renamed from: e0 */
    private final boolean m38591e0(int destinationId, boolean inclusive, boolean saveState) {
        NavDestination destination;
        if (this.backQueue.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = CollectionsKt.m151109W0(this.backQueue).iterator();
        do {
            if (!it.hasNext()) {
                destination = null;
                break;
            }
            destination = ((NavBackStackEntry) it.next()).getDestination();
            Navigator navigatorMo38733d = this._navigatorProvider.mo38733d(destination.getNavigatorName());
            if (inclusive || destination.getId() != destinationId) {
                arrayList.add(navigatorMo38733d);
            }
        } while (destination.getId() != destinationId);
        if (destination != null) {
            return m38612u(arrayList, destination, inclusive, saveState);
        }
        Log.i("NavController", "Ignoring popBackStack to destination " + NavDestination.INSTANCE.m38764b(this.context, destinationId) + " as it was not found on the current back stack");
        return false;
    }

    /* JADX INFO: renamed from: f0 */
    private final boolean m38593f0(Object route, boolean inclusive, boolean saveState) {
        return m38595g0(m38616z(route), inclusive, saveState);
    }

    /* JADX INFO: renamed from: g0 */
    private final boolean m38595g0(String route, boolean inclusive, boolean saveState) {
        Object objPrevious;
        boolean zM38761y;
        if (this.backQueue.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = this.backQueue;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
            zM38761y = navBackStackEntry.getDestination().m38761y(route, navBackStackEntry.m38556c());
            if (inclusive || !zM38761y) {
                arrayList.add(this._navigatorProvider.mo38733d(navBackStackEntry.getDestination().getNavigatorName()));
            }
        } while (!zM38761y);
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) objPrevious;
        NavDestination destination = navBackStackEntry2 != null ? navBackStackEntry2.getDestination() : null;
        if (destination != null) {
            return m38612u(arrayList, destination, inclusive, saveState);
        }
        Log.i("NavController", "Ignoring popBackStack to route " + route + " as it was not found on the current back stack");
        return false;
    }

    /* JADX INFO: renamed from: h0 */
    static /* synthetic */ boolean m38597h0(NavController navController, int i3, boolean z2, boolean z3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popBackStackInternal");
        }
        if ((i4 & 4) != 0) {
            z3 = false;
        }
        return navController.m38591e0(i3, z2, z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final void m38599i0(NavBackStackEntry popUpTo, boolean saveState, ArrayDeque savedState) {
        NavControllerViewModel navControllerViewModel;
        StateFlow stateFlowM38994c;
        Set set;
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.backQueue.last();
        if (!Intrinsics.m151739e(navBackStackEntry, popUpTo)) {
            throw new IllegalStateException(("Attempted to pop " + popUpTo.getDestination() + ", which is not the top of the back stack (" + navBackStackEntry.getDestination() + ')').toString());
        }
        CollectionsKt.m151071P(this.backQueue);
        NavControllerNavigatorState navControllerNavigatorState = (NavControllerNavigatorState) this.navigatorState.get(get_navigatorProvider().mo38733d(navBackStackEntry.getDestination().getNavigatorName()));
        boolean z2 = true;
        if ((navControllerNavigatorState == null || (stateFlowM38994c = navControllerNavigatorState.getTransitionsInProgress()) == null || (set = (Set) stateFlowM38994c.getValue()) == null || !set.contains(navBackStackEntry)) && !this.parentToChildCount.containsKey(navBackStackEntry)) {
            z2 = false;
        }
        Lifecycle.State state = navBackStackEntry.getLifecycle().getState();
        Lifecycle.State state2 = Lifecycle.State.CREATED;
        if (state.m31339b(state2)) {
            if (saveState) {
                navBackStackEntry.m38563k(state2);
                savedState.addFirst(new NavBackStackEntryState(navBackStackEntry));
            }
            if (z2) {
                navBackStackEntry.m38563k(state2);
            } else {
                navBackStackEntry.m38563k(Lifecycle.State.DESTROYED);
                m38646u0(navBackStackEntry);
            }
        }
        if (saveState || z2 || (navControllerViewModel = this.viewModel) == null) {
            return;
        }
        navControllerViewModel.m38679h(navBackStackEntry.getId());
    }

    /* JADX INFO: renamed from: j0 */
    static /* synthetic */ void m38601j0(NavController navController, NavBackStackEntry navBackStackEntry, boolean z2, ArrayDeque arrayDeque, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: popEntryFromBackStack");
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            arrayDeque = new ArrayDeque();
        }
        navController.m38599i0(navBackStackEntry, z2, arrayDeque);
    }

    /* JADX INFO: renamed from: n0 */
    private final boolean m38606n0(int id, Bundle args, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        if (!this.backStackMap.containsKey(Integer.valueOf(id))) {
            return false;
        }
        final String str = (String) this.backStackMap.get(Integer.valueOf(id));
        CollectionsKt.m151066K(this.backStackMap.values(), new Function1<String, Boolean>() { // from class: androidx.navigation.NavController$restoreStateInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(String str2) {
                return Boolean.valueOf(Intrinsics.m151739e(str2, str));
            }
        });
        return m38613v(m38577M((ArrayDeque) TypeIntrinsics.m151800d(this.backStackStates).remove(str)), args, navOptions, navigatorExtras);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m38608p(NavDestination node, Bundle finalArgs, NavBackStackEntry backStackEntry, List restoredEntries) {
        NavBackStackEntry navBackStackEntry;
        Object objPrevious;
        Object objPrevious2;
        Bundle bundle = finalArgs;
        NavBackStackEntry navBackStackEntry2 = backStackEntry;
        List list = restoredEntries;
        NavDestination destination = backStackEntry.getDestination();
        if (!(destination instanceof FloatingWindow)) {
            while (!this.backQueue.isEmpty() && (((NavBackStackEntry) this.backQueue.last()).getDestination() instanceof FloatingWindow) && m38597h0(this, ((NavBackStackEntry) this.backQueue.last()).getDestination().getId(), true, false, 4, null)) {
            }
        }
        ArrayDeque<NavBackStackEntry> arrayDeque = new ArrayDeque();
        Object obj = null;
        if (node instanceof NavGraph) {
            NavDestination navDestination = destination;
            while (true) {
                Intrinsics.m151741g(navDestination);
                NavGraph parent = navDestination.getParent();
                if (parent != null) {
                    ListIterator listIterator = list.listIterator(restoredEntries.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious2 = null;
                            break;
                        }
                        objPrevious2 = listIterator.previous();
                    } while (!Intrinsics.m151739e(((NavBackStackEntry) objPrevious2).getDestination(), parent));
                    NavBackStackEntry navBackStackEntryM38565b = (NavBackStackEntry) objPrevious2;
                    if (navBackStackEntryM38565b == null) {
                        navBackStackEntry = navBackStackEntry2;
                        navBackStackEntryM38565b = NavBackStackEntry.Companion.m38565b(NavBackStackEntry.INSTANCE, this.context, parent, finalArgs, m38623H(), this.viewModel, null, null, 96, null);
                    } else {
                        navBackStackEntry = navBackStackEntry2;
                    }
                    arrayDeque.addFirst(navBackStackEntryM38565b);
                    if (!this.backQueue.isEmpty() && ((NavBackStackEntry) this.backQueue.last()).getDestination() == parent) {
                        m38601j0(this, (NavBackStackEntry) this.backQueue.last(), false, null, 6, null);
                    }
                } else {
                    destination = destination;
                    navBackStackEntry = navBackStackEntry2;
                }
                if (parent == 0 || parent == node) {
                    break;
                }
                navBackStackEntry2 = navBackStackEntry;
                arrayDeque = arrayDeque;
                navDestination = parent;
                bundle = bundle;
                list = list;
                destination = destination;
            }
        } else {
            arrayDeque = arrayDeque;
            destination = destination;
            list = list;
            navBackStackEntry = navBackStackEntry2;
            bundle = bundle;
        }
        NavDestination destination2 = arrayDeque.isEmpty() ? destination : ((NavBackStackEntry) arrayDeque.first()).getDestination();
        while (destination2 != null && m38648w(destination2.getId()) != destination2) {
            destination2 = destination2.getParent();
            if (destination2 != null) {
                Bundle bundle2 = (bundle == null || !finalArgs.isEmpty()) ? bundle : null;
                ListIterator listIterator2 = list.listIterator(restoredEntries.size());
                do {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator2.previous();
                } while (!Intrinsics.m151739e(((NavBackStackEntry) objPrevious).getDestination(), destination2));
                NavBackStackEntry navBackStackEntryM38565b2 = (NavBackStackEntry) objPrevious;
                if (navBackStackEntryM38565b2 == null) {
                    navBackStackEntryM38565b2 = NavBackStackEntry.Companion.m38565b(NavBackStackEntry.INSTANCE, this.context, destination2, destination2.m38750f(bundle2), m38623H(), this.viewModel, null, null, 96, null);
                }
                arrayDeque.addFirst(navBackStackEntryM38565b2);
            }
        }
        if (!arrayDeque.isEmpty()) {
            destination = ((NavBackStackEntry) arrayDeque.first()).getDestination();
        }
        while (!this.backQueue.isEmpty() && (((NavBackStackEntry) this.backQueue.last()).getDestination() instanceof NavGraph)) {
            NavDestination destination3 = ((NavBackStackEntry) this.backQueue.last()).getDestination();
            Intrinsics.m151742h(destination3, "null cannot be cast to non-null type androidx.navigation.NavGraph");
            if (((NavGraph) destination3).getNodes().m2638e(destination.getId()) != null) {
                break;
            } else {
                m38601j0(this, (NavBackStackEntry) this.backQueue.last(), false, null, 6, null);
            }
        }
        NavBackStackEntry navBackStackEntry3 = (NavBackStackEntry) this.backQueue.m150837m();
        if (navBackStackEntry3 == null) {
            navBackStackEntry3 = (NavBackStackEntry) arrayDeque.m150837m();
        }
        if (!Intrinsics.m151739e(navBackStackEntry3 != null ? navBackStackEntry3.getDestination() : null, this._graph)) {
            ListIterator listIterator3 = list.listIterator(restoredEntries.size());
            while (listIterator3.hasPrevious()) {
                Object objPrevious3 = listIterator3.previous();
                NavDestination destination4 = ((NavBackStackEntry) objPrevious3).getDestination();
                NavGraph navGraph = this._graph;
                Intrinsics.m151741g(navGraph);
                if (Intrinsics.m151739e(destination4, navGraph)) {
                    obj = objPrevious3;
                    break;
                }
            }
            NavBackStackEntry navBackStackEntryM38565b3 = (NavBackStackEntry) obj;
            if (navBackStackEntryM38565b3 == null) {
                NavBackStackEntry.Companion companion = NavBackStackEntry.INSTANCE;
                Context context = this.context;
                NavGraph navGraph2 = this._graph;
                Intrinsics.m151741g(navGraph2);
                NavGraph navGraph3 = this._graph;
                Intrinsics.m151741g(navGraph3);
                navBackStackEntryM38565b3 = NavBackStackEntry.Companion.m38565b(companion, context, navGraph2, navGraph3.m38750f(bundle), m38623H(), this.viewModel, null, null, 96, null);
            }
            arrayDeque.addFirst(navBackStackEntryM38565b3);
        }
        for (NavBackStackEntry navBackStackEntry4 : arrayDeque) {
            Object obj2 = this.navigatorState.get(this._navigatorProvider.mo38733d(navBackStackEntry4.getDestination().getNavigatorName()));
            if (obj2 == null) {
                throw new IllegalStateException(("NavigatorBackStack for " + node.getNavigatorName() + " should already be created").toString());
            }
            ((NavControllerNavigatorState) obj2).m38657o(navBackStackEntry4);
        }
        this.backQueue.addAll(arrayDeque);
        this.backQueue.add(navBackStackEntry);
        for (NavBackStackEntry navBackStackEntry5 : CollectionsKt.m151107U0(arrayDeque, navBackStackEntry)) {
            NavGraph parent2 = navBackStackEntry5.getDestination().getParent();
            if (parent2 != null) {
                m38580P(navBackStackEntry5, m38617A(parent2.getId()));
            }
        }
    }

    /* JADX INFO: renamed from: q */
    static /* synthetic */ void m38609q(NavController navController, NavDestination navDestination, Bundle bundle, NavBackStackEntry navBackStackEntry, List list, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEntryToBackStack");
        }
        if ((i3 & 8) != 0) {
            list = CollectionsKt.m151042n();
        }
        navController.m38608p(navDestination, bundle, navBackStackEntry, list);
    }

    /* JADX INFO: renamed from: s */
    private final boolean m38610s(int destinationId) {
        Iterator it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            ((NavControllerNavigatorState) it.next()).m38999m(true);
        }
        boolean zM38606n0 = m38606n0(destinationId, null, NavOptionsBuilderKt.m38854a(new Function1<NavOptionsBuilder, Unit>() { // from class: androidx.navigation.NavController$clearBackStackInternal$restored$1
            /* JADX INFO: renamed from: b */
            public final void m38660b(NavOptionsBuilder navOptions) {
                Intrinsics.m151744j(navOptions, "$this$navOptions");
                navOptions.m38849g(true);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m38660b((NavOptionsBuilder) obj);
                return Unit.f175455a;
            }
        }), null);
        Iterator it2 = this.navigatorState.values().iterator();
        while (it2.hasNext()) {
            ((NavControllerNavigatorState) it2.next()).m38999m(false);
        }
        return zM38606n0 && m38591e0(destinationId, true, false);
    }

    /* JADX INFO: renamed from: t */
    private final boolean m38611t() {
        while (!this.backQueue.isEmpty() && (((NavBackStackEntry) this.backQueue.last()).getDestination() instanceof NavGraph)) {
            m38601j0(this, (NavBackStackEntry) this.backQueue.last(), false, null, 6, null);
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.backQueue.m150838o();
        if (navBackStackEntry != null) {
            this.backStackEntriesToDispatch.add(navBackStackEntry);
        }
        this.dispatchReentrantCount++;
        m38647v0();
        int i3 = this.dispatchReentrantCount - 1;
        this.dispatchReentrantCount = i3;
        if (i3 == 0) {
            List<NavBackStackEntry> listR1 = CollectionsKt.m151143r1(this.backStackEntriesToDispatch);
            this.backStackEntriesToDispatch.clear();
            for (NavBackStackEntry navBackStackEntry2 : listR1) {
                Iterator it = this.onDestinationChangedListeners.iterator();
                while (it.hasNext()) {
                    ((OnDestinationChangedListener) it.next()).mo38658a(this, navBackStackEntry2.getDestination(), navBackStackEntry2.m38556c());
                }
                this._currentBackStackEntryFlow.mo159240c(navBackStackEntry2);
            }
            this._currentBackStack.mo159240c(CollectionsKt.m151143r1(this.backQueue));
            this._visibleEntries.mo159240c(m38636k0());
        }
        return navBackStackEntry != null;
    }

    /* JADX INFO: renamed from: u */
    private final boolean m38612u(List popOperations, NavDestination foundDestination, boolean inclusive, final boolean saveState) {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final ArrayDeque arrayDeque = new ArrayDeque();
        Iterator it = popOperations.iterator();
        while (it.hasNext()) {
            Navigator navigator = (Navigator) it.next();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            m38589d0(navigator, (NavBackStackEntry) this.backQueue.last(), saveState, new Function1<NavBackStackEntry, Unit>() { // from class: androidx.navigation.NavController$executePopOperations$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m38661b(NavBackStackEntry entry) {
                    Intrinsics.m151744j(entry, "entry");
                    booleanRef2.f175962b = true;
                    booleanRef.f175962b = true;
                    this.m38599i0(entry, saveState, arrayDeque);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m38661b((NavBackStackEntry) obj);
                    return Unit.f175455a;
                }
            });
            if (!booleanRef2.f175962b) {
                break;
            }
        }
        if (saveState) {
            if (!inclusive) {
                for (NavDestination navDestination : SequencesKt.m157805M(SequencesKt.m157785i(foundDestination, new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavController$executePopOperations$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final NavDestination invoke(NavDestination destination) {
                        Intrinsics.m151744j(destination, "destination");
                        NavGraph parent = destination.getParent();
                        if (parent == null || parent.getStartDestId() != destination.getId()) {
                            return null;
                        }
                        return destination.getParent();
                    }
                }), new Function1<NavDestination, Boolean>() { // from class: androidx.navigation.NavController$executePopOperations$3
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(NavDestination destination) {
                        Intrinsics.m151744j(destination, "destination");
                        return Boolean.valueOf(!this.f45743g.backStackMap.containsKey(Integer.valueOf(destination.getId())));
                    }
                })) {
                    Map map = this.backStackMap;
                    Integer numValueOf = Integer.valueOf(navDestination.getId());
                    NavBackStackEntryState navBackStackEntryState = (NavBackStackEntryState) arrayDeque.m150837m();
                    map.put(numValueOf, navBackStackEntryState != null ? navBackStackEntryState.getId() : null);
                }
            }
            if (!arrayDeque.isEmpty()) {
                NavBackStackEntryState navBackStackEntryState2 = (NavBackStackEntryState) arrayDeque.first();
                Iterator f182958a = SequencesKt.m157805M(SequencesKt.m157785i(m38648w(navBackStackEntryState2.getDestinationId()), new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavController$executePopOperations$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final NavDestination invoke(NavDestination destination) {
                        Intrinsics.m151744j(destination, "destination");
                        NavGraph parent = destination.getParent();
                        if (parent == null || parent.getStartDestId() != destination.getId()) {
                            return null;
                        }
                        return destination.getParent();
                    }
                }), new Function1<NavDestination, Boolean>() { // from class: androidx.navigation.NavController$executePopOperations$6
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(NavDestination destination) {
                        Intrinsics.m151744j(destination, "destination");
                        return Boolean.valueOf(!this.f45745g.backStackMap.containsKey(Integer.valueOf(destination.getId())));
                    }
                }).getF180295a();
                while (f182958a.hasNext()) {
                    this.backStackMap.put(Integer.valueOf(((NavDestination) f182958a.next()).getId()), navBackStackEntryState2.getId());
                }
                if (this.backStackMap.values().contains(navBackStackEntryState2.getId())) {
                    this.backStackStates.put(navBackStackEntryState2.getId(), arrayDeque);
                }
            }
        }
        m38614w0();
        return booleanRef.f175962b;
    }

    /* JADX INFO: renamed from: v */
    private final boolean m38613v(final List entries, final Bundle args, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        NavBackStackEntry navBackStackEntry;
        NavDestination destination;
        ArrayList<List> arrayList = new ArrayList();
        ArrayList<NavBackStackEntry> arrayList2 = new ArrayList();
        for (Object obj : entries) {
            if (!(((NavBackStackEntry) obj).getDestination() instanceof NavGraph)) {
                arrayList2.add(obj);
            }
        }
        for (NavBackStackEntry navBackStackEntry2 : arrayList2) {
            List list = (List) CollectionsKt.m151095I0(arrayList);
            if (Intrinsics.m151739e((list == null || (navBackStackEntry = (NavBackStackEntry) CollectionsKt.m151093G0(list)) == null || (destination = navBackStackEntry.getDestination()) == null) ? null : destination.getNavigatorName(), navBackStackEntry2.getDestination().getNavigatorName())) {
                list.add(navBackStackEntry2);
            } else {
                arrayList.add(CollectionsKt.m151048t(navBackStackEntry2));
            }
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        for (List list2 : arrayList) {
            Navigator navigatorMo38733d = this._navigatorProvider.mo38733d(((NavBackStackEntry) CollectionsKt.m151148u0(list2)).getDestination().getNavigatorName());
            final Ref.IntRef intRef = new Ref.IntRef();
            m38582V(navigatorMo38733d, list2, navOptions, navigatorExtras, new Function1<NavBackStackEntry, Unit>() { // from class: androidx.navigation.NavController$executeRestoreState$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m38666b(NavBackStackEntry entry) {
                    List listN;
                    Intrinsics.m151744j(entry, "entry");
                    booleanRef.f175962b = true;
                    int iIndexOf = entries.indexOf(entry);
                    if (iIndexOf != -1) {
                        int i3 = iIndexOf + 1;
                        listN = entries.subList(intRef.f175967b, i3);
                        intRef.f175967b = i3;
                    } else {
                        listN = CollectionsKt.m151042n();
                    }
                    this.m38608p(entry.getDestination(), args, entry, listN);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    m38666b((NavBackStackEntry) obj2);
                    return Unit.f175455a;
                }
            });
        }
        return booleanRef.f175962b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    /* JADX INFO: renamed from: w0 */
    private final void m38614w0() {
        boolean z2;
        OnBackPressedCallback onBackPressedCallback = this.onBackPressedCallback;
        if (this.enableOnBackPressedCallback) {
            z2 = m38575F() > 1;
        }
        onBackPressedCallback.m298m(z2);
    }

    /* JADX INFO: renamed from: y */
    private final String m38615y(int[] deepLink) {
        NavGraph navGraph;
        NavGraph navGraph2 = this._graph;
        int length = deepLink.length;
        int i3 = 0;
        while (true) {
            NavDestination navDestinationM38779I = null;
            if (i3 >= length) {
                return null;
            }
            int i4 = deepLink[i3];
            if (i3 == 0) {
                NavGraph navGraph3 = this._graph;
                Intrinsics.m151741g(navGraph3);
                if (navGraph3.getId() == i4) {
                    navDestinationM38779I = this._graph;
                }
            } else {
                Intrinsics.m151741g(navGraph2);
                navDestinationM38779I = navGraph2.m38779I(i4);
            }
            if (navDestinationM38779I == null) {
                return NavDestination.INSTANCE.m38764b(this.context, i4);
            }
            if (i3 != deepLink.length - 1 && (navDestinationM38779I instanceof NavGraph)) {
                while (true) {
                    navGraph = (NavGraph) navDestinationM38779I;
                    Intrinsics.m151741g(navGraph);
                    if (!(navGraph.m38779I(navGraph.getStartDestId()) instanceof NavGraph)) {
                        break;
                    }
                    navDestinationM38779I = navGraph.m38779I(navGraph.getStartDestId());
                }
                navGraph2 = navGraph;
            }
            i3++;
        }
    }

    /* JADX INFO: renamed from: z */
    private final String m38616z(Object route) {
        NavDestination navDestinationM38649x = m38649x(m38622G(), RouteSerializerKt.m39156e(SerializersKt.m159855b(Reflection.m151767b(route.getClass()))), true);
        if (navDestinationM38649x == null) {
            throw new IllegalArgumentException(("Destination with route " + Reflection.m151767b(route.getClass()).mo151714I() + " cannot be found in navigation graph " + this._graph).toString());
        }
        Map mapM38754l = navDestinationM38649x.m38754l();
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.m151195f(mapM38754l.size()));
        for (Map.Entry entry : mapM38754l.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((NavArgument) entry.getValue()).getType());
        }
        return RouteSerializerKt.m39157f(route, linkedHashMap);
    }

    /* JADX INFO: renamed from: A */
    public NavBackStackEntry m38617A(int destinationId) {
        Object objPrevious;
        ArrayDeque arrayDeque = this.backQueue;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (((NavBackStackEntry) objPrevious).getDestination().getId() != destinationId);
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) objPrevious;
        if (navBackStackEntry != null) {
            return navBackStackEntry;
        }
        throw new IllegalArgumentException(("No destination with ID " + destinationId + " is on the NavController's back stack. The current destination is " + m38621E()).toString());
    }

    /* JADX INFO: renamed from: B */
    public final NavBackStackEntry m38618B(String route) {
        Object objPrevious;
        NavBackStackEntry navBackStackEntry;
        Intrinsics.m151744j(route, "route");
        ArrayDeque arrayDeque = this.backQueue;
        ListIterator<E> listIterator = arrayDeque.listIterator(arrayDeque.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            navBackStackEntry = (NavBackStackEntry) objPrevious;
        } while (!navBackStackEntry.getDestination().m38761y(route, navBackStackEntry.m38556c()));
        NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) objPrevious;
        if (navBackStackEntry2 != null) {
            return navBackStackEntry2;
        }
        throw new IllegalArgumentException(("No destination with route " + route + " is on the NavController's back stack. The current destination is " + m38621E()).toString());
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: D */
    public NavBackStackEntry m38620D() {
        return (NavBackStackEntry) this.backQueue.m150838o();
    }

    /* JADX INFO: renamed from: E */
    public NavDestination m38621E() {
        NavBackStackEntry navBackStackEntryM38620D = m38620D();
        if (navBackStackEntryM38620D != null) {
            return navBackStackEntryM38620D.getDestination();
        }
        return null;
    }

    /* JADX INFO: renamed from: G */
    public NavGraph m38622G() {
        NavGraph navGraph = this._graph;
        if (navGraph == null) {
            throw new IllegalStateException("You must call setGraph() before calling getGraph()");
        }
        Intrinsics.m151742h(navGraph, "null cannot be cast to non-null type androidx.navigation.NavGraph");
        return navGraph;
    }

    /* JADX INFO: renamed from: H */
    public final Lifecycle.State m38623H() {
        return this.lifecycleOwner == null ? Lifecycle.State.CREATED : this.hostLifecycleState;
    }

    /* JADX INFO: renamed from: I */
    public NavInflater m38624I() {
        return (NavInflater) this.navInflater.getValue();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public NavigatorProvider get_navigatorProvider() {
        return this._navigatorProvider;
    }

    /* JADX INFO: renamed from: L */
    public boolean m38626L(Intent intent) {
        int[] intArray;
        NavGraph navGraphM38576K;
        NavDestination.DeepLinkMatch deepLinkMatchM38787T;
        NavDestination navDestinationM38779I;
        NavGraph navGraph;
        Bundle bundle;
        int i3 = 0;
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            try {
                intArray = extras.getIntArray("android-support-nav:controller:deepLinkIds");
            } catch (Exception e3) {
                Log.e("NavController", "handleDeepLink() could not extract deepLink from " + intent, e3);
                intArray = null;
            }
        } else {
            intArray = null;
        }
        ArrayList parcelableArrayList = extras != null ? extras.getParcelableArrayList("android-support-nav:controller:deepLinkArgs") : null;
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        if ((intArray == null || intArray.length == 0) && (deepLinkMatchM38787T = (navGraphM38576K = m38576K(this.backQueue)).m38787T(new NavDeepLinkRequest(intent), true, true, navGraphM38576K)) != null) {
            NavDestination destination = deepLinkMatchM38787T.getDestination();
            int[] iArrM38741h = NavDestination.m38741h(destination, null, 1, null);
            Bundle bundleM38750f = destination.m38750f(deepLinkMatchM38787T.getMatchingArgs());
            if (bundleM38750f != null) {
                bundle2.putAll(bundleM38750f);
            }
            intArray = iArrM38741h;
            parcelableArrayList = null;
        }
        if (intArray == null || intArray.length == 0) {
            return false;
        }
        String strM38615y = m38615y(intArray);
        if (strM38615y != null) {
            Log.i("NavController", "Could not find destination " + strM38615y + " in the navigation graph, ignoring the deep link from " + intent);
            return false;
        }
        bundle2.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        int length = intArray.length;
        Bundle[] bundleArr = new Bundle[length];
        for (int i4 = 0; i4 < length; i4++) {
            Bundle bundle4 = new Bundle();
            bundle4.putAll(bundle2);
            if (parcelableArrayList != null && (bundle = (Bundle) parcelableArrayList.get(i4)) != null) {
                bundle4.putAll(bundle);
            }
            bundleArr[i4] = bundle4;
        }
        int flags = intent.getFlags();
        int i5 = 268435456 & flags;
        if (i5 != 0 && (flags & 32768) == 0) {
            intent.addFlags(32768);
            TaskStackBuilder taskStackBuilderM26873b = TaskStackBuilder.m26871f(this.context).m26873b(intent);
            Intrinsics.m151743i(taskStackBuilderM26873b, "create(context).addNextI…ntWithParentStack(intent)");
            taskStackBuilderM26873b.m26876g();
            Activity activity = this.activity;
            if (activity != null) {
                activity.finish();
                activity.overridePendingTransition(0, 0);
            }
            return true;
        }
        if (i5 != 0) {
            if (!this.backQueue.isEmpty()) {
                NavGraph navGraph2 = this._graph;
                Intrinsics.m151741g(navGraph2);
                m38597h0(this, navGraph2.getId(), true, false, 4, null);
            }
            while (i3 < intArray.length) {
                int i6 = intArray[i3];
                int i7 = i3 + 1;
                Bundle bundle5 = bundleArr[i3];
                final NavDestination navDestinationM38648w = m38648w(i6);
                if (navDestinationM38648w == null) {
                    throw new IllegalStateException("Deep Linking failed: destination " + NavDestination.INSTANCE.m38764b(this.context, i6) + " cannot be found from the current destination " + m38621E());
                }
                m38581U(navDestinationM38648w, bundle5, NavOptionsBuilderKt.m38854a(new Function1<NavOptionsBuilder, Unit>() { // from class: androidx.navigation.NavController$handleDeepLink$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m38667b(NavOptionsBuilder navOptions) {
                        Intrinsics.m151744j(navOptions, "$this$navOptions");
                        navOptions.m38844a(new Function1<AnimBuilder, Unit>() { // from class: androidx.navigation.NavController$handleDeepLink$2.1
                            /* JADX INFO: renamed from: b */
                            public final void m38668b(AnimBuilder anim) {
                                Intrinsics.m151744j(anim, "$this$anim");
                                anim.m38526e(0);
                                anim.m38527f(0);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                m38668b((AnimBuilder) obj);
                                return Unit.f175455a;
                            }
                        });
                        NavDestination navDestination = navDestinationM38648w;
                        if (navDestination instanceof NavGraph) {
                            Sequence<NavDestination> sequenceM38765c = NavDestination.INSTANCE.m38765c(navDestination);
                            NavController navController = this;
                            for (NavDestination navDestination2 : sequenceM38765c) {
                                NavDestination navDestinationM38621E = navController.m38621E();
                                if (Intrinsics.m151739e(navDestination2, navDestinationM38621E != null ? navDestinationM38621E.getParent() : null)) {
                                    return;
                                }
                            }
                            if (NavController.f45696I) {
                                navOptions.m38846c(NavGraph.INSTANCE.m38789b(this.m38622G()).getId(), new Function1<PopUpToBuilder, Unit>() { // from class: androidx.navigation.NavController$handleDeepLink$2.2
                                    /* JADX INFO: renamed from: b */
                                    public final void m38669b(PopUpToBuilder popUpTo) {
                                        Intrinsics.m151744j(popUpTo, "$this$popUpTo");
                                        popUpTo.m39002c(true);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                        m38669b((PopUpToBuilder) obj);
                                        return Unit.f175455a;
                                    }
                                });
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m38667b((NavOptionsBuilder) obj);
                        return Unit.f175455a;
                    }
                }), null);
                i3 = i7;
            }
            this.deepLinkHandled = true;
            return true;
        }
        NavGraph navGraph3 = this._graph;
        int length2 = intArray.length;
        for (int i8 = 0; i8 < length2; i8++) {
            int i9 = intArray[i8];
            Bundle bundle6 = bundleArr[i8];
            if (i8 == 0) {
                navDestinationM38779I = this._graph;
            } else {
                Intrinsics.m151741g(navGraph3);
                navDestinationM38779I = navGraph3.m38779I(i9);
            }
            if (navDestinationM38779I == null) {
                throw new IllegalStateException("Deep Linking failed: destination " + NavDestination.INSTANCE.m38764b(this.context, i9) + " cannot be found in graph " + navGraph3);
            }
            if (i8 == intArray.length - 1) {
                NavOptions.Builder builder = new NavOptions.Builder();
                NavGraph navGraph4 = this._graph;
                Intrinsics.m151741g(navGraph4);
                m38581U(navDestinationM38779I, bundle6, NavOptions.Builder.m38831k(builder, navGraph4.getId(), true, false, 4, null).m38833b(0).m38834c(0).m38832a(), null);
            } else if (navDestinationM38779I instanceof NavGraph) {
                while (true) {
                    navGraph = (NavGraph) navDestinationM38779I;
                    Intrinsics.m151741g(navGraph);
                    if (!(navGraph.m38779I(navGraph.getStartDestId()) instanceof NavGraph)) {
                        break;
                    }
                    navDestinationM38779I = navGraph.m38779I(navGraph.getStartDestId());
                }
                navGraph3 = navGraph;
            }
        }
        this.deepLinkHandled = true;
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void m38627Q(int resId) {
        m38628R(resId, null);
    }

    /* JADX INFO: renamed from: R */
    public void m38628R(int resId, Bundle args) {
        m38629S(resId, args, null);
    }

    /* JADX INFO: renamed from: S */
    public void m38629S(int resId, Bundle args, NavOptions navOptions) {
        m38630T(resId, args, navOptions, null);
    }

    /* JADX INFO: renamed from: T */
    public void m38630T(int resId, Bundle args, NavOptions navOptions, Navigator.Extras navigatorExtras) {
        int iM38531b;
        NavDestination destination = this.backQueue.isEmpty() ? this._graph : ((NavBackStackEntry) this.backQueue.last()).getDestination();
        if (destination == null) {
            throw new IllegalStateException("No current destination found. Ensure a navigation graph has been set for NavController " + this + '.');
        }
        NavAction navActionM38753k = destination.m38753k(resId);
        Bundle bundle = null;
        if (navActionM38753k != null) {
            if (navOptions == null) {
                navOptions = navActionM38753k.getNavOptions();
            }
            iM38531b = navActionM38753k.getDestinationId();
            Bundle bundleM38530a = navActionM38753k.getDefaultArguments();
            if (bundleM38530a != null) {
                bundle = new Bundle();
                bundle.putAll(bundleM38530a);
            }
        } else {
            iM38531b = resId;
        }
        if (args != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putAll(args);
        }
        if (iM38531b == 0 && navOptions != null && (navOptions.getPopUpToId() != -1 || navOptions.getPopUpToRoute() != null || navOptions.getPopUpToRouteClass() != null)) {
            if (navOptions.getPopUpToRoute() != null) {
                String popUpToRoute = navOptions.getPopUpToRoute();
                Intrinsics.m151741g(popUpToRoute);
                m38586b0(this, popUpToRoute, navOptions.getPopUpToInclusive(), false, 4, null);
                return;
            } else if (navOptions.getPopUpToRouteClass() != null) {
                KClass popUpToRouteClass = navOptions.getPopUpToRouteClass();
                Intrinsics.m151741g(popUpToRouteClass);
                m38632Y(RouteSerializerKt.m39156e(SerializersKt.m159855b(popUpToRouteClass)), navOptions.getPopUpToInclusive());
                return;
            } else {
                if (navOptions.getPopUpToId() != -1) {
                    m38632Y(navOptions.getPopUpToId(), navOptions.getPopUpToInclusive());
                    return;
                }
                return;
            }
        }
        if (iM38531b == 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        NavDestination navDestinationM38648w = m38648w(iM38531b);
        if (navDestinationM38648w != null) {
            m38581U(navDestinationM38648w, bundle, navOptions, navigatorExtras);
            return;
        }
        NavDestination.Companion companion = NavDestination.INSTANCE;
        String strM38764b = companion.m38764b(this.context, iM38531b);
        if (navActionM38753k == null) {
            throw new IllegalArgumentException("Navigation action/destination " + strM38764b + " cannot be found from the current destination " + destination);
        }
        throw new IllegalArgumentException(("Navigation destination " + strM38764b + " referenced from action " + companion.m38764b(this.context, resId) + " cannot be found from the current destination " + destination).toString());
    }

    /* JADX INFO: renamed from: X */
    public boolean m38631X() {
        if (this.backQueue.isEmpty()) {
            return false;
        }
        NavDestination navDestinationM38621E = m38621E();
        Intrinsics.m151741g(navDestinationM38621E);
        return m38632Y(navDestinationM38621E.getId(), true);
    }

    /* JADX INFO: renamed from: Y */
    public boolean m38632Y(int destinationId, boolean inclusive) {
        return m38633Z(destinationId, inclusive, false);
    }

    /* JADX INFO: renamed from: Z */
    public boolean m38633Z(int destinationId, boolean inclusive, boolean saveState) {
        return m38591e0(destinationId, inclusive, saveState) && m38611t();
    }

    /* JADX INFO: renamed from: a0 */
    public final boolean m38634a0(String route, boolean inclusive, boolean saveState) {
        Intrinsics.m151744j(route, "route");
        return m38595g0(route, inclusive, saveState) && m38611t();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m38635c0(NavBackStackEntry popUpTo, Function0 onComplete) {
        Intrinsics.m151744j(popUpTo, "popUpTo");
        Intrinsics.m151744j(onComplete, "onComplete");
        int iIndexOf = this.backQueue.indexOf(popUpTo);
        if (iIndexOf < 0) {
            Log.i("NavController", "Ignoring pop of " + popUpTo + " as it was not found on the current back stack");
            return;
        }
        int i3 = iIndexOf + 1;
        if (i3 != this.backQueue.size()) {
            m38591e0(((NavBackStackEntry) this.backQueue.get(i3)).getDestination().getId(), true, false);
        }
        m38601j0(this, popUpTo, false, null, 6, null);
        onComplete.invoke();
        m38614w0();
        m38611t();
    }

    /* JADX INFO: renamed from: k0 */
    public final List m38636k0() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.navigatorState.values().iterator();
        while (it.hasNext()) {
            Iterable iterable = (Iterable) ((NavControllerNavigatorState) it.next()).getTransitionsInProgress().getValue();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                if (!arrayList.contains(navBackStackEntry) && !navBackStackEntry.getMaxLifecycle().m31339b(Lifecycle.State.STARTED)) {
                    arrayList2.add(obj);
                }
            }
            CollectionsKt.m151060E(arrayList, arrayList2);
        }
        ArrayDeque arrayDeque = this.backQueue;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayDeque) {
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) obj2;
            if (!arrayList.contains(navBackStackEntry2) && navBackStackEntry2.getMaxLifecycle().m31339b(Lifecycle.State.STARTED)) {
                arrayList3.add(obj2);
            }
        }
        CollectionsKt.m151060E(arrayList, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (!(((NavBackStackEntry) obj3).getDestination() instanceof NavGraph)) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    /* JADX INFO: renamed from: l0 */
    public void m38637l0(OnDestinationChangedListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.onDestinationChangedListeners.remove(listener);
    }

    /* JADX INFO: renamed from: m0 */
    public void m38638m0(Bundle navState) {
        if (navState == null) {
            return;
        }
        navState.setClassLoader(this.context.getClassLoader());
        this.navigatorStateToRestore = navState.getBundle("android-support-nav:controller:navigatorState");
        this.backStackToRestore = navState.getParcelableArray("android-support-nav:controller:backStack");
        this.backStackStates.clear();
        int[] intArray = navState.getIntArray("android-support-nav:controller:backStackDestIds");
        ArrayList<String> stringArrayList = navState.getStringArrayList("android-support-nav:controller:backStackIds");
        if (intArray != null && stringArrayList != null) {
            int length = intArray.length;
            int i3 = 0;
            int i4 = 0;
            while (i3 < length) {
                this.backStackMap.put(Integer.valueOf(intArray[i3]), stringArrayList.get(i4));
                i3++;
                i4++;
            }
        }
        ArrayList<String> stringArrayList2 = navState.getStringArrayList("android-support-nav:controller:backStackStates");
        if (stringArrayList2 != null) {
            for (String id : stringArrayList2) {
                Parcelable[] parcelableArray = navState.getParcelableArray("android-support-nav:controller:backStackStates:" + id);
                if (parcelableArray != null) {
                    Map map = this.backStackStates;
                    Intrinsics.m151743i(id, "id");
                    ArrayDeque arrayDeque = new ArrayDeque(parcelableArray.length);
                    Iterator itM151696a = ArrayIteratorKt.m151696a(parcelableArray);
                    while (itM151696a.hasNext()) {
                        Parcelable parcelable = (Parcelable) itM151696a.next();
                        Intrinsics.m151742h(parcelable, "null cannot be cast to non-null type androidx.navigation.NavBackStackEntryState");
                        arrayDeque.add((NavBackStackEntryState) parcelable);
                    }
                    map.put(id, arrayDeque);
                }
            }
        }
        this.deepLinkHandled = navState.getBoolean("android-support-nav:controller:deepLinkHandled");
    }

    /* JADX INFO: renamed from: o0 */
    public Bundle m38639o0() {
        Bundle bundle;
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : this._navigatorProvider.m38990e().entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleMo38983i = ((Navigator) entry.getValue()).mo38983i();
            if (bundleMo38983i != null) {
                arrayList.add(str);
                bundle2.putBundle(str, bundleMo38983i);
            }
        }
        if (arrayList.isEmpty()) {
            bundle = null;
        } else {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        }
        if (!this.backQueue.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Parcelable[] parcelableArr = new Parcelable[this.backQueue.size()];
            Iterator<E> it = this.backQueue.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                parcelableArr[i3] = new NavBackStackEntryState((NavBackStackEntry) it.next());
                i3++;
            }
            bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
        }
        if (!this.backStackMap.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            int[] iArr = new int[this.backStackMap.size()];
            ArrayList<String> arrayList2 = new ArrayList<>();
            int i4 = 0;
            for (Map.Entry entry2 : this.backStackMap.entrySet()) {
                int iIntValue = ((Number) entry2.getKey()).intValue();
                String str2 = (String) entry2.getValue();
                iArr[i4] = iIntValue;
                arrayList2.add(str2);
                i4++;
            }
            bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
            bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
        }
        if (!this.backStackStates.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            ArrayList<String> arrayList3 = new ArrayList<>();
            for (Map.Entry entry3 : this.backStackStates.entrySet()) {
                String str3 = (String) entry3.getKey();
                ArrayDeque arrayDeque = (ArrayDeque) entry3.getValue();
                arrayList3.add(str3);
                Parcelable[] parcelableArr2 = new Parcelable[arrayDeque.size()];
                int i5 = 0;
                for (Object obj : arrayDeque) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.m151052x();
                    }
                    parcelableArr2[i5] = (NavBackStackEntryState) obj;
                    i5 = i6;
                }
                bundle.putParcelableArray("android-support-nav:controller:backStackStates:" + str3, parcelableArr2);
            }
            bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
        }
        if (this.deepLinkHandled) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", this.deepLinkHandled);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: p0 */
    public void m38640p0(int graphResId) {
        m38643r0(m38624I().m38817b(graphResId), null);
    }

    /* JADX INFO: renamed from: q0 */
    public void m38641q0(int graphResId, Bundle startDestinationArgs) {
        m38643r0(m38624I().m38817b(graphResId), startDestinationArgs);
    }

    /* JADX INFO: renamed from: r */
    public void m38642r(OnDestinationChangedListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.onDestinationChangedListeners.add(listener);
        if (this.backQueue.isEmpty()) {
            return;
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.backQueue.last();
        listener.mo38658a(this, navBackStackEntry.getDestination(), navBackStackEntry.m38556c());
    }

    /* JADX INFO: renamed from: r0 */
    public void m38643r0(NavGraph graph, Bundle startDestinationArgs) {
        Intrinsics.m151744j(graph, "graph");
        if (!Intrinsics.m151739e(this._graph, graph)) {
            NavGraph navGraph = this._graph;
            if (navGraph != null) {
                for (Integer id : new ArrayList(this.backStackMap.keySet())) {
                    Intrinsics.m151743i(id, "id");
                    m38610s(id.intValue());
                }
                m38597h0(this, navGraph.getId(), true, false, 4, null);
            }
            this._graph = graph;
            m38583W(startDestinationArgs);
            return;
        }
        int iM2648r = graph.getNodes().m2648r();
        for (int i3 = 0; i3 < iM2648r; i3++) {
            NavDestination navDestination = (NavDestination) graph.getNodes().m2649s(i3);
            NavGraph navGraph2 = this._graph;
            Intrinsics.m151741g(navGraph2);
            int iM2644n = navGraph2.getNodes().m2644n(i3);
            NavGraph navGraph3 = this._graph;
            Intrinsics.m151741g(navGraph3);
            navGraph3.getNodes().m2647q(iM2644n, navDestination);
        }
        for (NavBackStackEntry navBackStackEntry : this.backQueue) {
            List<NavDestination> listW = CollectionsKt.m151078W(SequencesKt.m157807O(NavDestination.INSTANCE.m38765c(navBackStackEntry.getDestination())));
            NavDestination navDestinationM38779I = this._graph;
            Intrinsics.m151741g(navDestinationM38779I);
            for (NavDestination navDestination2 : listW) {
                if (!Intrinsics.m151739e(navDestination2, this._graph) || !Intrinsics.m151739e(navDestinationM38779I, graph)) {
                    if (navDestinationM38779I instanceof NavGraph) {
                        navDestinationM38779I = ((NavGraph) navDestinationM38779I).m38779I(navDestination2.getId());
                        Intrinsics.m151741g(navDestinationM38779I);
                    }
                }
            }
            navBackStackEntry.m38562j(navDestinationM38779I);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public void mo38644s0(LifecycleOwner owner) {
        Lifecycle lifecycle;
        Intrinsics.m151744j(owner, "owner");
        if (Intrinsics.m151739e(owner, this.lifecycleOwner)) {
            return;
        }
        LifecycleOwner lifecycleOwner = this.lifecycleOwner;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.mo31330d(this.lifecycleObserver);
        }
        this.lifecycleOwner = owner;
        owner.getLifecycle().mo31327a(this.lifecycleObserver);
    }

    /* JADX INFO: renamed from: t0 */
    public void mo38645t0(ViewModelStore viewModelStore) {
        Intrinsics.m151744j(viewModelStore, "viewModelStore");
        NavControllerViewModel navControllerViewModel = this.viewModel;
        NavControllerViewModel.Companion companion = NavControllerViewModel.INSTANCE;
        if (Intrinsics.m151739e(navControllerViewModel, companion.m38680a(viewModelStore))) {
            return;
        }
        if (!this.backQueue.isEmpty()) {
            throw new IllegalStateException("ViewModelStore should be set before setGraph call");
        }
        this.viewModel = companion.m38680a(viewModelStore);
    }

    /* JADX INFO: renamed from: u0 */
    public final NavBackStackEntry m38646u0(NavBackStackEntry child) {
        Intrinsics.m151744j(child, "child");
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.childToParentEntries.remove(child);
        if (navBackStackEntry == null) {
            return null;
        }
        AtomicInteger atomicInteger = (AtomicInteger) this.parentToChildCount.get(navBackStackEntry);
        Integer numValueOf = atomicInteger != null ? Integer.valueOf(atomicInteger.decrementAndGet()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            NavControllerNavigatorState navControllerNavigatorState = (NavControllerNavigatorState) this.navigatorState.get(this._navigatorProvider.mo38733d(navBackStackEntry.getDestination().getNavigatorName()));
            if (navControllerNavigatorState != null) {
                navControllerNavigatorState.mo38652e(navBackStackEntry);
            }
            this.parentToChildCount.remove(navBackStackEntry);
        }
        return navBackStackEntry;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m38647v0() {
        AtomicInteger atomicInteger;
        StateFlow stateFlowM38994c;
        Set set;
        List<NavBackStackEntry> listR1 = CollectionsKt.m151143r1(this.backQueue);
        if (listR1.isEmpty()) {
            return;
        }
        NavDestination destination = ((NavBackStackEntry) CollectionsKt.m151093G0(listR1)).getDestination();
        ArrayList arrayList = new ArrayList();
        if (destination instanceof FloatingWindow) {
            Iterator it = CollectionsKt.m151109W0(listR1).iterator();
            while (it.hasNext()) {
                NavDestination destination2 = ((NavBackStackEntry) it.next()).getDestination();
                arrayList.add(destination2);
                if (!(destination2 instanceof FloatingWindow) && !(destination2 instanceof NavGraph)) {
                    break;
                }
            }
        }
        HashMap map = new HashMap();
        for (NavBackStackEntry navBackStackEntry : CollectionsKt.m151109W0(listR1)) {
            Lifecycle.State maxLifecycle = navBackStackEntry.getMaxLifecycle();
            NavDestination destination3 = navBackStackEntry.getDestination();
            if (destination != null && destination3.getId() == destination.getId()) {
                Lifecycle.State state = Lifecycle.State.RESUMED;
                if (maxLifecycle != state) {
                    NavControllerNavigatorState navControllerNavigatorState = (NavControllerNavigatorState) this.navigatorState.get(get_navigatorProvider().mo38733d(navBackStackEntry.getDestination().getNavigatorName()));
                    if (Intrinsics.m151739e((navControllerNavigatorState == null || (stateFlowM38994c = navControllerNavigatorState.getTransitionsInProgress()) == null || (set = (Set) stateFlowM38994c.getValue()) == null) ? null : Boolean.valueOf(set.contains(navBackStackEntry)), Boolean.TRUE) || ((atomicInteger = (AtomicInteger) this.parentToChildCount.get(navBackStackEntry)) != null && atomicInteger.get() == 0)) {
                        map.put(navBackStackEntry, Lifecycle.State.STARTED);
                    } else {
                        map.put(navBackStackEntry, state);
                    }
                }
                NavDestination navDestination = (NavDestination) CollectionsKt.m151152w0(arrayList);
                if (navDestination != null && navDestination.getId() == destination3.getId()) {
                    CollectionsKt.m151069N(arrayList);
                }
                destination = destination.getParent();
            } else if (arrayList.isEmpty() || destination3.getId() != ((NavDestination) CollectionsKt.m151148u0(arrayList)).getId()) {
                navBackStackEntry.m38563k(Lifecycle.State.CREATED);
            } else {
                NavDestination navDestination2 = (NavDestination) CollectionsKt.m151069N(arrayList);
                if (maxLifecycle == Lifecycle.State.RESUMED) {
                    navBackStackEntry.m38563k(Lifecycle.State.STARTED);
                } else {
                    Lifecycle.State state2 = Lifecycle.State.STARTED;
                    if (maxLifecycle != state2) {
                        map.put(navBackStackEntry, state2);
                    }
                }
                NavGraph parent = navDestination2.getParent();
                if (parent != null && !arrayList.contains(parent)) {
                    arrayList.add(parent);
                }
            }
        }
        for (NavBackStackEntry navBackStackEntry2 : listR1) {
            Lifecycle.State state3 = (Lifecycle.State) map.get(navBackStackEntry2);
            if (state3 != null) {
                navBackStackEntry2.m38563k(state3);
            } else {
                navBackStackEntry2.m38564l();
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final NavDestination m38648w(int destinationId) {
        NavDestination destination;
        NavGraph navGraph = this._graph;
        if (navGraph == null) {
            return null;
        }
        Intrinsics.m151741g(navGraph);
        if (navGraph.getId() == destinationId) {
            return this._graph;
        }
        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) this.backQueue.m150838o();
        if (navBackStackEntry == null || (destination = navBackStackEntry.getDestination()) == null) {
            destination = this._graph;
            Intrinsics.m151741g(destination);
        }
        return m38649x(destination, destinationId, false);
    }

    /* JADX INFO: renamed from: x */
    public final NavDestination m38649x(NavDestination navDestination, int i3, boolean z2) {
        NavGraph navGraph;
        Intrinsics.m151744j(navDestination, "<this>");
        if (navDestination.getId() == i3) {
            return navDestination;
        }
        if (navDestination instanceof NavGraph) {
            navGraph = (NavGraph) navDestination;
        } else {
            NavGraph parent = navDestination.getParent();
            Intrinsics.m151741g(parent);
            navGraph = parent;
        }
        return navGraph.m38782N(i3, navGraph, z2);
    }
}
