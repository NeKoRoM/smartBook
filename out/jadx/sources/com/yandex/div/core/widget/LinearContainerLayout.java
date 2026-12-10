package com.yandex.div.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.widget.DivLayoutParams;
import com.yandex.div.internal.widget.DivViewGroup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.properties.ReadWriteProperty;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b?\n\u0002\u0010\u0007\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0016\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ7\u0010$\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0014¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0014¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b)\u0010\u0018J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010\u0018J\u001f\u0010+\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010,J!\u0010\"\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010-J9\u0010.\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00122\u0006\u00100\u001a\u00020\u0007H\u0002¢\u0006\u0004\b1\u00102J\u0017\u0010!\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u00104J\u001f\u00105\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b5\u0010\u001eJ'\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b:\u0010;J7\u0010>\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0012H\u0002¢\u0006\u0004\b>\u0010?J/\u0010@\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0012H\u0002¢\u0006\u0004\b@\u0010AJ/\u0010B\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010=\u001a\u00020\u0012H\u0002¢\u0006\u0004\bB\u0010AJ\u001f\u0010C\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\bC\u0010\u001eJ\u001f\u0010D\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\bD\u0010EJ/\u0010I\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u0007H\u0002¢\u0006\u0004\bI\u0010\u0011J\u001f\u0010L\u001a\u00020\u00122\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u0007H\u0002¢\u0006\u0004\bL\u0010MJ'\u0010N\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\bN\u0010OJ/\u0010R\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u0007H\u0002¢\u0006\u0004\bR\u0010SJ/\u0010T\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010H\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\bT\u0010\u0011J\u001f\u0010U\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u00072\u0006\u0010K\u001a\u00020\u0007H\u0002¢\u0006\u0004\bU\u0010VJ\u001f\u0010W\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\bW\u0010\u001eJ'\u0010X\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\bX\u00109J\u001f\u0010Y\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\bY\u0010;J\u001f\u0010\\\u001a\u00020\u00122\u0006\u0010Z\u001a\u00020\u00072\u0006\u0010[\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\\\u0010MJ'\u0010]\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b]\u00109J'\u0010^\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b^\u00109J\u001f\u0010 \u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010EJ'\u0010`\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010_\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b`\u0010OJ'\u0010a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\ba\u0010OJ'\u0010b\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010J\u001a\u00020\u0007H\u0002¢\u0006\u0004\bb\u0010OJ'\u0010d\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010c\u001a\u00020\u0012H\u0002¢\u0006\u0004\bd\u0010eJ\u001f\u0010f\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\bf\u0010EJ'\u0010h\u001a\u00020\u00072\u0006\u00107\u001a\u0002062\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010g\u001a\u00020\u0007H\u0002¢\u0006\u0004\bh\u0010iJ\u001f\u0010l\u001a\u00020\u000f2\u0006\u0010j\u001a\u00020\u00072\u0006\u0010k\u001a\u00020\u0007H\u0002¢\u0006\u0004\bl\u0010\u001eJ\u001f\u0010o\u001a\u00020\u00072\u0006\u0010m\u001a\u00020\u00072\u0006\u0010n\u001a\u00020\u0007H\u0002¢\u0006\u0004\bo\u0010VJ\u0017\u0010p\u001a\u00020\u000f2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\bp\u0010qJ/\u0010r\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\br\u0010\u0011J/\u0010s\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\bs\u0010\u0011J7\u0010t\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010g\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u0007H\u0002¢\u0006\u0004\bt\u0010uJ\u001f\u0010y\u001a\u00020v2\u0006\u0010w\u001a\u00020v2\u0006\u0010x\u001a\u00020\u0007H\u0002¢\u0006\u0004\by\u0010zR\u0016\u0010|\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010XR\u0016\u0010~\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010XR9\u0010\u0087\u0001\u001a\u00020\u00072\u0006\u0010\u007f\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u001f\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u0012\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0005\b\u0082\u0001\u0010\u001a\"\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0089\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010XR\u0018\u0010\u008b\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010XR\u0018\u0010\u008d\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010XR\u0017\u0010\u008e\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010XR1\u0010\u0093\u0001\u001a\u00020v2\u0006\u0010\u007f\u001a\u00020v8V@VX\u0096\u008e\u0002¢\u0006\u0017\n\u0005\b \u0010\u0081\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0017\u0010\u0094\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010XR\u0017\u0010\u0095\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010XR\u0017\u0010\u0096\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010XR\u0017\u0010\u0097\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010XR\u0017\u0010\u0098\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010XR\u0017\u0010\u0099\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010XR\u001b\u0010\u009c\u0001\u001a\u00070\u009a\u0001R\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b'\u0010\u009b\u0001R\u0017\u0010\u009d\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010XR\u0018\u0010\u009f\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010XR8\u0010¨\u0001\u001a\u0005\u0018\u00010 \u00012\n\u0010¡\u0001\u001a\u0005\u0018\u00010 \u00018\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R8\u0010¬\u0001\u001a\u00020\u00072\u0006\u0010\u007f\u001a\u00020\u00078F@FX\u0087\u008e\u0002¢\u0006\u001e\n\u0005\by\u0010\u0081\u0001\u0012\u0006\b«\u0001\u0010\u0086\u0001\u001a\u0005\b©\u0001\u0010\u001a\"\u0006\bª\u0001\u0010\u0084\u0001R\u001d\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u0002060\u00ad\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bU\u0010®\u0001R\u001e\u0010³\u0001\u001a\t\u0012\u0004\u0012\u0002060°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0017\u0010´\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010XR\u001e\u0010¶\u0001\u001a\t\u0012\u0004\u0012\u0002060°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010²\u0001R\u0018\u0010¸\u0001\u001a\u00020v8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b1\u0010·\u0001R\u0017\u0010¹\u0001\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010fR\u0016\u0010»\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bº\u0001\u0010\u001aR\u0016\u0010½\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010\u001aR\u001b\u0010¿\u0001\u001a\u00020\u0007*\u0002068BX\u0082\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010¾\u0001R\u001a\u0010P\u001a\u00020\u0007*\u0002068BX\u0082\u0004¢\u0006\b\u001a\u0006\bµ\u0001\u0010¾\u0001R\u0016\u0010Á\u0001\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bÀ\u0001\u0010\u001aR\u0016\u0010Â\u0001\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b·\u0001\u0010\u0014R\u001b\u0010Ä\u0001\u001a\u00020v*\u00020&8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009e\u0001\u0010Ã\u0001R\u001b\u0010Å\u0001\u001a\u00020v*\u00020&8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010Ã\u0001¨\u0006Æ\u0001"}, m150671d2 = {"Lcom/yandex/div/core/widget/LinearContainerLayout;", "Lcom/yandex/div/internal/widget/DivViewGroup;", "Lcom/yandex/div/core/widget/AspectView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "", "d0", "(IIII)V", "", "shouldDelayChildPressedState", "()Z", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "getBaseline", "()I", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "changed", "l", "t", "r", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "onLayout", "(ZIIII)V", "Lcom/yandex/div/internal/widget/DivLayoutParams;", "s", "()Lcom/yandex/div/internal/widget/DivLayoutParams;", TtmlNode.TAG_P, "o", CampaignEx.JSON_KEY_AD_Q, "(Landroid/graphics/Canvas;I)V", "(Landroid/graphics/Canvas;I)Lkotlin/Unit;", C13832nb.f102296q, "(Landroid/graphics/Canvas;IIII)Lkotlin/Unit;", "childIndex", "B", "(I)Z", "index", "(I)I", "Q", "Landroid/view/View;", "child", "J", "(Landroid/view/View;II)V", "D", "(Landroid/view/View;I)Z", "considerWidth", "considerHeight", "R", "(Landroid/view/View;IIZZ)V", "K", "(Landroid/view/View;IIZ)V", "N", "m", "O", "(Landroid/view/View;I)V", "heightSize", "heightSpec", "initialMaxWidth", "W", "delta", "spec", "S", "(II)Z", "X", "(III)V", "maxWidth", "height", "U", "(Landroid/view/View;III)V", "a0", "x", "(II)I", "M", "I", "E", "dimension", "parentMeasureSpec", "C", "L", "P", "widthSize", "V", "Y", "b0", "measureChild", CampaignEx.JSON_KEY_AD_K, "(Landroid/view/View;IZ)V", "Z", "width", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(Landroid/view/View;II)I", "measureSpec", "childSize", "f0", "current", "additional", "z", "e0", "(Landroid/view/View;)V", "H", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "c0", "(Landroid/view/View;IIII)V", "", "weight", "size", "w", "(FI)F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "maxBaselineAscent", "f", "maxBaselineDescent", "<set-?>", "g", "Lkotlin/properties/ReadWriteProperty;", "getOrientation", "setOrientation", "(I)V", "getOrientation$annotations", "()V", "orientation", "h", "totalLength", "i", "totalConstrainedLength", "j", "totalMatchParentLength", "childMeasuredState", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "aspectRatio", "dividerWidth", "dividerHeight", "dividerMarginTop", "dividerMarginBottom", "dividerMarginLeft", "dividerMarginRight", "Lcom/yandex/div/internal/widget/DivViewGroup$OffsetsHolder;", "Lcom/yandex/div/internal/widget/DivViewGroup$OffsetsHolder;", "offsetsHolder", "firstVisibleChildIndex", "u", "lastVisibleChildIndex", "Landroid/graphics/drawable/Drawable;", "value", "v", "Landroid/graphics/drawable/Drawable;", "getDividerDrawable", "()Landroid/graphics/drawable/Drawable;", "setDividerDrawable", "(Landroid/graphics/drawable/Drawable;)V", "dividerDrawable", "getShowDividers", "setShowDividers", "getShowDividers$annotations", "showDividers", "", "Ljava/util/List;", "constrainedChildren", "", "y", "Ljava/util/Set;", "skippedMatchParentChildren", "maxCrossSize", "A", "crossMatchParentChildren", "F", "totalWeight", "hasDefinedCrossSize", "getDividerHeightWithMargins", "dividerHeightWithMargins", "getDividerWidthWithMargins", "dividerWidthWithMargins", "(Landroid/view/View;)I", "maxHeight", "getVisibleChildCount", "visibleChildCount", "isVertical", "(Lcom/yandex/div/internal/widget/DivLayoutParams;)F", "fixedHorizontalWeight", "fixedVerticalWeight", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public class LinearContainerLayout extends DivViewGroup implements AspectView {

    /* JADX INFO: renamed from: D */
    static final /* synthetic */ KProperty[] f134258D = {Reflection.m151771f(new MutablePropertyReference1Impl(LinearContainerLayout.class, "orientation", "getOrientation()I", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(LinearContainerLayout.class, "aspectRatio", "getAspectRatio()F", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(LinearContainerLayout.class, "showDividers", "getShowDividers()I", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Set crossMatchParentChildren;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float totalWeight;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean hasDefinedCrossSize;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int maxBaselineAscent;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int maxBaselineDescent;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ReadWriteProperty orientation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int totalLength;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private int totalConstrainedLength;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int totalMatchParentLength;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private int childMeasuredState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final ReadWriteProperty aspectRatio;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int dividerWidth;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int dividerHeight;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private int dividerMarginTop;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private int dividerMarginBottom;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private int dividerMarginLeft;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int dividerMarginRight;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final DivViewGroup.OffsetsHolder offsetsHolder;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private int firstVisibleChildIndex;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private int lastVisibleChildIndex;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private Drawable dividerDrawable;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final ReadWriteProperty showDividers;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final List constrainedChildren;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Set skippedMatchParentChildren;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private int maxCrossSize;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearContainerLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.maxBaselineAscent = -1;
        this.maxBaselineDescent = -1;
        this.orientation = ViewsKt.m122727d(0, null, 2, null);
        this.aspectRatio = AspectView.INSTANCE.m122577a();
        this.offsetsHolder = new DivViewGroup.OffsetsHolder(this, 0.0f, 0.0f, 0, 7, null);
        this.firstVisibleChildIndex = -1;
        this.lastVisibleChildIndex = -1;
        this.showDividers = ViewsKt.m122727d(0, null, 2, null);
        this.constrainedChildren = new ArrayList();
        this.skippedMatchParentChildren = new LinkedHashSet();
        this.crossMatchParentChildren = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: A */
    private final int m122663A(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        return ((DivLayoutParams) layoutParams).getMaxWidth();
    }

    /* JADX INFO: renamed from: B */
    private final boolean m122664B(int childIndex) {
        if (childIndex == this.firstVisibleChildIndex) {
            if ((getShowDividers() & 1) == 0) {
                return false;
            }
        } else {
            if (childIndex <= this.lastVisibleChildIndex) {
                if ((getShowDividers() & 2) == 0) {
                    return false;
                }
                for (int i3 = childIndex - 1; -1 < i3; i3--) {
                    View childAt = getChildAt(childIndex);
                    Intrinsics.m151743i(childAt, "getChildAt(childIndex)");
                    if (childAt.getVisibility() != 8) {
                        return true;
                    }
                }
                return false;
            }
            if ((getShowDividers() & 4) == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: C */
    private final boolean m122665C(int dimension, int parentMeasureSpec) {
        return (dimension == -1 && ViewsKt.m122728e(parentMeasureSpec)) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    private final boolean m122666D(View child, int heightMeasureSpec) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        return m122665C(((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams)).height, heightMeasureSpec);
    }

    /* JADX INFO: renamed from: E */
    private final boolean m122667E(View child, int widthMeasureSpec) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        return m122665C(((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams)).width, widthMeasureSpec);
    }

    /* JADX INFO: renamed from: F */
    private final boolean m122668F() {
        return getOrientation() == 1;
    }

    /* JADX INFO: renamed from: G */
    private final void m122669G(int left, int top, int right, int bottom) {
        int i3;
        int i4;
        int baseline;
        int verticalPaddings$div_release = (bottom - top) - getVerticalPaddings$div_release();
        int iM27870F = ViewCompat.m27870F(this);
        float f3 = (right - left) - this.totalLength;
        float paddingLeft = getPaddingLeft();
        this.offsetsHolder.m123719d(f3, GravityCompat.m27752b(getHorizontalGravity$div_release(), iM27870F), getVisibleChildCount());
        float firstChildOffset = paddingLeft + this.offsetsHolder.getFirstChildOffset();
        IntProgression intProgressionM120819c = com.yandex.div.core.util.ViewsKt.m120819c(this, 0, getChildCount());
        int first = intProgressionM120819c.getFirst();
        int last = intProgressionM120819c.getLast();
        int step = intProgressionM120819c.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return;
        }
        while (true) {
            View childAt = getChildAt(first);
            if (childAt != null && childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                int iM123715f = DivViewGroup.INSTANCE.m123715f(divLayoutParams.getGravity());
                if (iM123715f < 0) {
                    iM123715f = getVerticalGravity$div_release();
                }
                int paddingTop = getPaddingTop();
                if (iM123715f == 16) {
                    i3 = (((verticalPaddings$div_release - measuredHeight) + ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin) - ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin) / 2;
                } else if (iM123715f != 48) {
                    if (iM123715f != 80) {
                        i3 = 0;
                    } else {
                        i4 = verticalPaddings$div_release - measuredHeight;
                        baseline = ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin;
                        i3 = i4 - baseline;
                    }
                } else if (!divLayoutParams.getIsBaselineAligned() || ((ViewGroup.MarginLayoutParams) divLayoutParams).height == -1 || childAt.getBaseline() == -1) {
                    i3 = ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin;
                } else {
                    i4 = this.maxBaselineAscent;
                    baseline = childAt.getBaseline();
                    i3 = i4 - baseline;
                }
                int i5 = paddingTop + i3;
                if (m122664B(com.yandex.div.core.util.ViewsKt.m120822f(this) ? first + 1 : first)) {
                    firstChildOffset += getDividerWidthWithMargins();
                }
                float f4 = firstChildOffset + ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin;
                m122691c0(childAt, MathKt.m151831d(f4), i5, measuredWidth, measuredHeight);
                firstChildOffset = f4 + measuredWidth + ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin + this.offsetsHolder.getSpaceBetweenChildren();
            }
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    /* JADX INFO: renamed from: H */
    private final void m122670H(int left, int top, int right, int bottom) {
        int horizontalPaddings$div_release = (right - left) - getHorizontalPaddings$div_release();
        float f3 = (bottom - top) - this.totalLength;
        float paddingTop = getPaddingTop();
        this.offsetsHolder.m123719d(f3, getVerticalGravity$div_release(), getVisibleChildCount());
        float firstChildOffset = paddingTop + this.offsetsHolder.getFirstChildOffset();
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View child = getChildAt(i3);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                int measuredWidth = child.getMeasuredWidth();
                int measuredHeight = child.getMeasuredHeight();
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                int iM123714e = DivViewGroup.INSTANCE.m123714e(divLayoutParams.getGravity());
                if (iM123714e < 0) {
                    iM123714e = getHorizontalGravity$div_release();
                }
                int iM27870F = ViewCompat.m27870F(this);
                int paddingLeft = getPaddingLeft();
                int iM27752b = GravityCompat.m27752b(iM123714e, iM27870F);
                int i4 = iM27752b != 1 ? (iM27752b == 3 || iM27752b != 5) ? ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin : (horizontalPaddings$div_release - measuredWidth) - ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin : (((horizontalPaddings$div_release - measuredWidth) + ((ViewGroup.MarginLayoutParams) divLayoutParams).leftMargin) - ((ViewGroup.MarginLayoutParams) divLayoutParams).rightMargin) / 2;
                int i5 = paddingLeft + i4;
                if (m122664B(i3)) {
                    firstChildOffset += getDividerHeightWithMargins();
                }
                float f4 = firstChildOffset + ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin;
                m122691c0(child, i5, MathKt.m151831d(f4), measuredWidth, measuredHeight);
                firstChildOffset = f4 + measuredHeight + ((ViewGroup.MarginLayoutParams) divLayoutParams).bottomMargin + this.offsetsHolder.getSpaceBetweenChildren();
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private final void m122671I(View child, int widthMeasureSpec, int heightMeasureSpec) {
        if (m122667E(child, widthMeasureSpec)) {
            ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
            DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
            int i3 = ((ViewGroup.MarginLayoutParams) divLayoutParams).width;
            if (i3 == -3) {
                m122674L(child, widthMeasureSpec, heightMeasureSpec);
            } else if (i3 != -1) {
                measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, 0);
            } else {
                m122678P(child, widthMeasureSpec, heightMeasureSpec);
            }
            this.childMeasuredState = View.combineMeasuredStates(this.childMeasuredState, child.getMeasuredState());
            m122693f0(heightMeasureSpec, child.getMeasuredHeight() + divLayoutParams.m123699h());
            m122692e0(child);
            this.totalLength = m122708z(this.totalLength, child.getMeasuredWidth() + divLayoutParams.m123694c());
        }
    }

    /* JADX INFO: renamed from: J */
    private final void m122672J(View child, int widthMeasureSpec, int heightMeasureSpec) {
        boolean z2;
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        boolean zM122728e = ViewsKt.m122728e(widthMeasureSpec);
        boolean zM122666D = m122666D(child, heightMeasureSpec);
        if (zM122728e) {
            z2 = zM122666D;
        } else {
            z2 = ((ViewGroup.MarginLayoutParams) divLayoutParams).width != -1;
        }
        if (z2) {
            m122680R(child, widthMeasureSpec, heightMeasureSpec, true, true);
            return;
        }
        if (!zM122728e) {
            this.crossMatchParentChildren.add(child);
        }
        if (zM122666D) {
            return;
        }
        this.skippedMatchParentChildren.add(child);
        int i3 = this.totalLength;
        ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams2, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        this.totalLength = m122708z(i3, ((DivLayoutParams) layoutParams2).m123699h());
    }

    /* JADX INFO: renamed from: K */
    private final void m122673K(View child, int widthMeasureSpec, int heightMeasureSpec, boolean considerHeight) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        int maxHeight = divLayoutParams.getMaxHeight();
        ((ViewGroup.MarginLayoutParams) divLayoutParams).height = -2;
        divLayoutParams.m123706o(Integer.MAX_VALUE);
        measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, 0);
        ((ViewGroup.MarginLayoutParams) divLayoutParams).height = -3;
        divLayoutParams.m123706o(maxHeight);
        if (considerHeight) {
            this.totalConstrainedLength = m122708z(this.totalConstrainedLength, child.getMeasuredHeight() + divLayoutParams.m123699h());
            if (this.constrainedChildren.contains(child)) {
                return;
            }
            this.constrainedChildren.add(child);
        }
    }

    /* JADX INFO: renamed from: L */
    private final void m122674L(View child, int widthMeasureSpec, int heightMeasureSpec) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        int maxWidth = divLayoutParams.getMaxWidth();
        ((ViewGroup.MarginLayoutParams) divLayoutParams).width = -2;
        divLayoutParams.m123707p(Integer.MAX_VALUE);
        measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, 0);
        ((ViewGroup.MarginLayoutParams) divLayoutParams).width = -3;
        divLayoutParams.m123707p(maxWidth);
        this.totalConstrainedLength = m122708z(this.totalConstrainedLength, child.getMeasuredWidth() + divLayoutParams.m123694c());
        this.constrainedChildren.add(child);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX INFO: renamed from: M */
    private final void m122675M(int widthMeasureSpec, int heightMeasureSpec) {
        boolean z2;
        this.maxBaselineAscent = -1;
        this.maxBaselineDescent = -1;
        boolean zM122728e = ViewsKt.m122728e(widthMeasureSpec);
        int iM122731h = getAspectRatio() == 0.0f ? heightMeasureSpec : zM122728e ? ViewsKt.m122731h(MathKt.m151831d(View.MeasureSpec.getSize(widthMeasureSpec) / getAspectRatio())) : ViewsKt.m122731h(0);
        int size = View.MeasureSpec.getSize(iM122731h);
        boolean zM122728e2 = ViewsKt.m122728e(iM122731h);
        boolean z3 = zM122728e2 || getAspectRatio() != 0.0f;
        this.hasDefinedCrossSize = z3;
        int iD = RangesKt.m151903d(zM122728e2 ? size : Math.max(getSuggestedMinimumHeight(), getVerticalPaddings$div_release()), 0);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View child = getChildAt(i3);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                if (m122664B(i3)) {
                    this.totalLength += getDividerWidthWithMargins();
                }
                float f3 = this.totalWeight;
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                this.totalWeight = f3 + m122703u((DivLayoutParams) layoutParams);
                if (this.hasDefinedCrossSize) {
                    z2 = true;
                } else {
                    ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
                    Intrinsics.m151742h(layoutParams2, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                    if (((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams2)).height != -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                this.hasDefinedCrossSize = z2;
                m122671I(child, widthMeasureSpec, iM122731h);
            }
        }
        int childCount2 = getChildCount();
        for (int i4 = 0; i4 < childCount2; i4++) {
            View child2 = getChildAt(i4);
            if (child2.getVisibility() != 8) {
                Intrinsics.m151743i(child2, "child");
                m122695l(child2, widthMeasureSpec);
            }
        }
        if (this.totalLength > 0 && m122664B(getChildCount())) {
            this.totalLength += getDividerWidthWithMargins();
        }
        this.totalLength += getHorizontalPaddings$div_release();
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(getSuggestedMinimumWidth(), this.totalLength), widthMeasureSpec, this.childMeasuredState);
        int i5 = 16777215 & iResolveSizeAndState;
        if (!zM122728e && getAspectRatio() != 0.0f) {
            size = MathKt.m151831d(i5 / getAspectRatio());
            iM122731h = ViewsKt.m122731h(size);
        }
        m122684V(widthMeasureSpec, i5, iM122731h);
        if (!z3) {
            int childCount3 = getChildCount();
            for (int i6 = 0; i6 < childCount3; i6++) {
                View child3 = getChildAt(i6);
                if (child3.getVisibility() != 8) {
                    Intrinsics.m151743i(child3, "child");
                    m122694k(child3, iM122731h, this.maxCrossSize == 0);
                }
            }
            this.maxCrossSize = Math.max(iD, this.maxCrossSize + getVerticalPaddings$div_release());
            int i7 = this.maxBaselineAscent;
            if (i7 != -1) {
                m122693f0(iM122731h, i7 + this.maxBaselineDescent);
            }
            size = View.resolveSize(this.maxCrossSize, iM122731h);
        }
        if (this.hasDefinedCrossSize) {
            iM122731h = ViewsKt.m122731h(size);
        }
        int childCount4 = getChildCount();
        for (int i8 = 0; i8 < childCount4; i8++) {
            View child4 = getChildAt(i8);
            if (child4.getVisibility() != 8) {
                Intrinsics.m151743i(child4, "child");
                m122688Z(child4, iM122731h);
            }
        }
        setMeasuredDimension(iResolveSizeAndState, View.resolveSizeAndState(size, iM122731h, this.childMeasuredState << 16));
    }

    /* JADX INFO: renamed from: N */
    private final void m122676N(View child, int widthMeasureSpec, int heightMeasureSpec, boolean considerHeight) {
        if (ViewsKt.m122728e(heightMeasureSpec)) {
            measureChildWithMargins(child, widthMeasureSpec, 0, ViewsKt.m122731h(0), 0);
            return;
        }
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) divLayoutParams).height = -2;
        measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, 0);
        ((ViewGroup.MarginLayoutParams) divLayoutParams).height = -1;
        if (considerHeight) {
            this.totalMatchParentLength = m122708z(this.totalMatchParentLength, child.getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: O */
    private final void m122677O(View child, int heightMeasureSpec) {
        if (m122666D(child, heightMeasureSpec)) {
            m122680R(child, ViewsKt.m122731h(this.maxCrossSize + getHorizontalPaddings$div_release()), heightMeasureSpec, false, true);
            this.skippedMatchParentChildren.remove(child);
        }
    }

    /* JADX INFO: renamed from: P */
    private final void m122678P(View child, int widthMeasureSpec, int heightMeasureSpec) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) divLayoutParams).width = -2;
        measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, 0);
        ((ViewGroup.MarginLayoutParams) divLayoutParams).width = -1;
        this.totalMatchParentLength = m122708z(this.totalMatchParentLength, child.getMeasuredWidth() + divLayoutParams.m123694c());
    }

    /* JADX INFO: renamed from: Q */
    private final void m122679Q(int widthMeasureSpec, int heightMeasureSpec) {
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        boolean z2 = View.MeasureSpec.getMode(widthMeasureSpec) == 1073741824;
        if (getAspectRatio() != 0.0f) {
            heightMeasureSpec = z2 ? ViewsKt.m122731h(MathKt.m151831d(size / getAspectRatio())) : ViewsKt.m122731h(0);
        }
        if (!z2) {
            size = Math.max(getSuggestedMinimumWidth(), getHorizontalPaddings$div_release());
        }
        int iD = RangesKt.m151903d(size, 0);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View child = getChildAt(i3);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                if (m122664B(i3)) {
                    this.totalLength += getDividerHeightWithMargins();
                }
                float f3 = this.totalWeight;
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                this.totalWeight = f3 + m122704v((DivLayoutParams) layoutParams);
                m122672J(child, widthMeasureSpec, heightMeasureSpec);
            }
        }
        m122696m(widthMeasureSpec, heightMeasureSpec);
        if (this.totalLength > 0 && m122664B(getChildCount())) {
            this.totalLength += getDividerHeightWithMargins();
        }
        this.totalLength += getVerticalPaddings$div_release();
        this.maxCrossSize = Math.max(iD, this.maxCrossSize + getHorizontalPaddings$div_release());
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        if (getAspectRatio() != 0.0f && !z2) {
            size2 = MathKt.m151831d((View.resolveSizeAndState(this.maxCrossSize, widthMeasureSpec, this.childMeasuredState) & 16777215) / getAspectRatio());
            heightMeasureSpec = ViewsKt.m122731h(size2);
            m122685W(widthMeasureSpec, size2, heightMeasureSpec, iD);
        } else if (getAspectRatio() != 0.0f || ViewsKt.m122728e(heightMeasureSpec)) {
            m122685W(widthMeasureSpec, size2, heightMeasureSpec, iD);
        } else {
            m122685W(widthMeasureSpec, Math.max(this.totalLength, getSuggestedMinimumHeight()), heightMeasureSpec, iD);
            size2 = Math.max(this.totalLength, getSuggestedMinimumHeight());
        }
        setMeasuredDimension(View.resolveSizeAndState(this.maxCrossSize, widthMeasureSpec, this.childMeasuredState), View.resolveSizeAndState(size2, heightMeasureSpec, this.childMeasuredState << 16));
    }

    /* JADX INFO: renamed from: R */
    private final void m122680R(View child, int widthMeasureSpec, int heightMeasureSpec, boolean considerWidth, boolean considerHeight) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        int i3 = ((ViewGroup.MarginLayoutParams) divLayoutParams).height;
        if (i3 == -3) {
            m122673K(child, widthMeasureSpec, heightMeasureSpec, considerHeight);
        } else if (i3 != -1) {
            measureChildWithMargins(child, widthMeasureSpec, 0, heightMeasureSpec, 0);
        } else {
            m122676N(child, widthMeasureSpec, heightMeasureSpec, considerHeight);
        }
        this.childMeasuredState = View.combineMeasuredStates(this.childMeasuredState, child.getMeasuredState());
        if (considerWidth) {
            m122693f0(widthMeasureSpec, child.getMeasuredWidth() + divLayoutParams.m123694c());
        }
        if (considerHeight) {
            this.totalLength = m122708z(this.totalLength, child.getMeasuredHeight() + divLayoutParams.m123699h());
        }
    }

    /* JADX INFO: renamed from: S */
    private final boolean m122681S(int delta, int spec) {
        if (!this.skippedMatchParentChildren.isEmpty()) {
            return true;
        }
        if (!ViewsKt.m122729f(spec)) {
            if (delta < 0) {
                if (this.totalConstrainedLength > 0 || this.totalWeight > 0.0f) {
                    return true;
                }
            } else if (ViewsKt.m122728e(spec) && delta > 0 && this.totalWeight > 0.0f) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: T */
    private final int m122682T(View child, int heightMeasureSpec, int width) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        child.measure(ViewsKt.m122731h(width), DivViewGroup.INSTANCE.m123710a(heightMeasureSpec, divLayoutParams.m123699h() + getVerticalPaddings$div_release(), ((ViewGroup.MarginLayoutParams) divLayoutParams).height, child.getMinimumHeight(), divLayoutParams.getMaxHeight()));
        return View.combineMeasuredStates(this.childMeasuredState, child.getMeasuredState() & (-16777216));
    }

    /* JADX INFO: renamed from: U */
    private final void m122683U(View child, int widthMeasureSpec, int maxWidth, int height) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        int i3 = ((ViewGroup.MarginLayoutParams) divLayoutParams).width;
        if (i3 == -1) {
            if (this.hasDefinedCrossSize) {
                widthMeasureSpec = ViewsKt.m122731h(maxWidth);
            } else {
                ((ViewGroup.MarginLayoutParams) divLayoutParams).width = -3;
            }
        }
        int iM123710a = DivViewGroup.INSTANCE.m123710a(widthMeasureSpec, getHorizontalPaddings$div_release() + divLayoutParams.m123694c(), ((ViewGroup.MarginLayoutParams) divLayoutParams).width, child.getMinimumWidth(), divLayoutParams.getMaxWidth());
        ((ViewGroup.MarginLayoutParams) divLayoutParams).width = i3;
        child.measure(iM123710a, ViewsKt.m122731h(height));
        this.childMeasuredState = View.combineMeasuredStates(this.childMeasuredState, child.getMeasuredState() & (-256));
    }

    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: V */
    private final void m122684V(int widthMeasureSpec, int widthSize, int heightMeasureSpec) {
        int i3 = widthSize - this.totalLength;
        List list = this.constrainedChildren;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (m122663A((View) it.next()) != Integer.MAX_VALUE) {
                }
            }
            if (!m122681S(i3, widthMeasureSpec)) {
                return;
            }
        } else if (!m122681S(i3, widthMeasureSpec)) {
            return;
        }
        this.totalLength = 0;
        m122687Y(widthMeasureSpec, heightMeasureSpec, i3);
        m122690b0(widthMeasureSpec, heightMeasureSpec, i3);
        this.totalLength += getHorizontalPaddings$div_release();
    }

    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: W */
    private final void m122685W(int widthMeasureSpec, int heightSize, int heightSpec, int initialMaxWidth) {
        int i3 = heightSize - this.totalLength;
        List list = this.constrainedChildren;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (m122707y((View) it.next()) != Integer.MAX_VALUE) {
                }
            }
            if (!m122681S(i3, heightSpec)) {
                return;
            }
        } else if (!m122681S(i3, heightSpec)) {
            return;
        }
        this.totalLength = 0;
        m122686X(widthMeasureSpec, heightSpec, i3);
        m122689a0(widthMeasureSpec, heightSpec, initialMaxWidth, i3);
        this.totalLength += getVerticalPaddings$div_release();
    }

    /* JADX INFO: renamed from: X */
    private final void m122686X(int widthMeasureSpec, int heightMeasureSpec, int delta) {
        int iM122706x = m122706x(delta, heightMeasureSpec);
        if (iM122706x >= 0) {
            for (View view : this.constrainedChildren) {
                if (m122707y(view) != Integer.MAX_VALUE) {
                    m122683U(view, widthMeasureSpec, this.maxCrossSize, Math.min(view.getMeasuredHeight(), m122707y(view)));
                }
            }
            return;
        }
        List list = this.constrainedChildren;
        if (list.size() > 1) {
            kotlin.collections.CollectionsKt.m151059D(list, new Comparator() { // from class: com.yandex.div.core.widget.LinearContainerLayout$remeasureConstrainedHeightChildren$$inlined$sortByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    View view2 = (View) obj2;
                    View view3 = (View) obj;
                    return ComparisonsKt.m151394d(Float.valueOf(view2.getMinimumHeight() / view2.getMeasuredHeight()), Float.valueOf(view3.getMinimumHeight() / view3.getMeasuredHeight()));
                }
            });
        }
        for (View view2 : this.constrainedChildren) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
            DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
            int measuredHeight = view2.getMeasuredHeight();
            int iM123699h = divLayoutParams.m123699h() + measuredHeight;
            m122683U(view2, widthMeasureSpec, this.maxCrossSize, RangesKt.m151907h(RangesKt.m151903d(MathKt.m151831d((iM123699h / this.totalConstrainedLength) * iM122706x) + measuredHeight, view2.getMinimumHeight()), divLayoutParams.getMaxHeight()));
            this.childMeasuredState = View.combineMeasuredStates(this.childMeasuredState, view2.getMeasuredState() & 16777216);
            this.totalConstrainedLength -= iM123699h;
            iM122706x -= view2.getMeasuredHeight() - measuredHeight;
        }
    }

    /* JADX INFO: renamed from: Y */
    private final void m122687Y(int widthMeasureSpec, int heightMeasureSpec, int delta) {
        int iM122706x = m122706x(delta, widthMeasureSpec);
        if (iM122706x >= 0) {
            for (View view : this.constrainedChildren) {
                if (m122663A(view) != Integer.MAX_VALUE) {
                    m122682T(view, heightMeasureSpec, Math.min(view.getMeasuredWidth(), m122663A(view)));
                }
            }
            return;
        }
        List list = this.constrainedChildren;
        if (list.size() > 1) {
            kotlin.collections.CollectionsKt.m151059D(list, new Comparator() { // from class: com.yandex.div.core.widget.LinearContainerLayout$remeasureConstrainedWidthChildren$$inlined$sortByDescending$1
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    View view2 = (View) obj2;
                    View view3 = (View) obj;
                    return ComparisonsKt.m151394d(Float.valueOf(view2.getMinimumWidth() / view2.getMeasuredWidth()), Float.valueOf(view3.getMinimumWidth() / view3.getMeasuredWidth()));
                }
            });
        }
        for (View view2 : this.constrainedChildren) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
            DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
            int measuredWidth = view2.getMeasuredWidth();
            int iM123694c = divLayoutParams.m123694c() + measuredWidth;
            m122682T(view2, heightMeasureSpec, RangesKt.m151907h(RangesKt.m151903d(MathKt.m151831d((iM123694c / this.totalConstrainedLength) * iM122706x) + measuredWidth, view2.getMinimumWidth()), divLayoutParams.getMaxWidth()));
            this.childMeasuredState = View.combineMeasuredStates(this.childMeasuredState, view2.getMeasuredState() & 16777216);
            this.totalConstrainedLength -= iM123694c;
            iM122706x -= view2.getMeasuredWidth() - measuredWidth;
        }
    }

    /* JADX INFO: renamed from: Z */
    private final void m122688Z(View child, int heightMeasureSpec) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        int i3 = ((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams)).height;
        if (i3 == -1 || i3 == -3) {
            m122682T(child, heightMeasureSpec, child.getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: a0 */
    private final void m122689a0(int widthMeasureSpec, int heightMeasureSpec, int initialMaxWidth, int delta) {
        int iM122706x = m122706x(delta, heightMeasureSpec);
        float fM122704v = this.totalWeight;
        int i3 = this.maxCrossSize;
        this.maxCrossSize = 0;
        int childCount = getChildCount();
        int i4 = iM122706x;
        for (int i5 = 0; i5 < childCount; i5++) {
            View child = getChildAt(i5);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                if (((ViewGroup.MarginLayoutParams) divLayoutParams).height == -1) {
                    if (iM122706x > 0) {
                        int iM122704v = (int) ((m122704v(divLayoutParams) * i4) / fM122704v);
                        fM122704v -= m122704v(divLayoutParams);
                        i4 -= iM122704v;
                        m122683U(child, widthMeasureSpec, i3, iM122704v);
                    } else if (this.skippedMatchParentChildren.contains(child)) {
                        m122683U(child, widthMeasureSpec, i3, 0);
                    }
                }
                m122693f0(widthMeasureSpec, child.getMeasuredWidth() + divLayoutParams.m123694c());
                this.totalLength = m122708z(this.totalLength, child.getMeasuredHeight() + divLayoutParams.m123699h());
            }
        }
        this.maxCrossSize = Math.max(initialMaxWidth, this.maxCrossSize + getHorizontalPaddings$div_release());
        KAssert kAssert = KAssert.f135472a;
        Integer numValueOf = Integer.valueOf(i3);
        Integer numValueOf2 = Integer.valueOf(this.maxCrossSize);
        if (Assert.m123228q()) {
            Assert.m123215d("Width of vertical container changed after remeasuring", numValueOf, numValueOf2);
        }
    }

    /* JADX INFO: renamed from: b0 */
    private final void m122690b0(int widthMeasureSpec, int heightMeasureSpec, int delta) {
        int iM122706x = m122706x(delta, widthMeasureSpec);
        float fM122703u = this.totalWeight;
        this.maxCrossSize = 0;
        this.maxBaselineAscent = -1;
        this.maxBaselineDescent = -1;
        int childCount = getChildCount();
        int i3 = iM122706x;
        for (int i4 = 0; i4 < childCount; i4++) {
            View child = getChildAt(i4);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
                if (((ViewGroup.MarginLayoutParams) divLayoutParams).width == -1) {
                    if (iM122706x > 0) {
                        int iM122703u = (int) ((m122703u(divLayoutParams) * i3) / fM122703u);
                        fM122703u -= m122703u(divLayoutParams);
                        i3 -= iM122703u;
                        m122682T(child, heightMeasureSpec, iM122703u);
                    } else {
                        m122682T(child, heightMeasureSpec, 0);
                    }
                }
                m122693f0(heightMeasureSpec, child.getMeasuredHeight() + divLayoutParams.m123699h());
                this.totalLength = m122708z(this.totalLength, child.getMeasuredWidth() + divLayoutParams.m123694c());
                m122692e0(child);
            }
        }
    }

    /* JADX INFO: renamed from: c0 */
    private final void m122691c0(View child, int left, int top, int width, int height) {
        child.layout(left, top, width + left, height + top);
    }

    /* JADX INFO: renamed from: e0 */
    private final void m122692e0(View child) {
        int baseline;
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        if (divLayoutParams.getIsBaselineAligned() && (baseline = child.getBaseline()) != -1) {
            this.maxBaselineAscent = Math.max(this.maxBaselineAscent, ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin + baseline);
            this.maxBaselineDescent = Math.max(this.maxBaselineDescent, (child.getMeasuredHeight() - baseline) - ((ViewGroup.MarginLayoutParams) divLayoutParams).topMargin);
        }
    }

    /* JADX INFO: renamed from: f0 */
    private final void m122693f0(int measureSpec, int childSize) {
        if (ViewsKt.m122728e(measureSpec)) {
            return;
        }
        this.maxCrossSize = Math.max(this.maxCrossSize, childSize);
    }

    private final int getDividerHeightWithMargins() {
        return this.dividerHeight + this.dividerMarginTop + this.dividerMarginBottom;
    }

    private final int getDividerWidthWithMargins() {
        return this.dividerWidth + this.dividerMarginRight + this.dividerMarginLeft;
    }

    public static /* synthetic */ void getOrientation$annotations() {
    }

    @ShowSeparatorsMode
    public static /* synthetic */ void getShowDividers$annotations() {
    }

    private final int getVisibleChildCount() {
        Iterator f180295a = ViewGroupKt.m28099b(this).getF180295a();
        int i3 = 0;
        while (f180295a.hasNext()) {
            if (!(((View) f180295a.next()).getVisibility() == 8) && (i3 = i3 + 1) < 0) {
                kotlin.collections.CollectionsKt.m151051w();
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: k */
    private final void m122694k(View child, int heightMeasureSpec, boolean measureChild) {
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        DivLayoutParams divLayoutParams = (DivLayoutParams) layoutParams;
        if (((ViewGroup.MarginLayoutParams) divLayoutParams).height != -1) {
            return;
        }
        if (measureChild) {
            this.maxCrossSize = Math.max(this.maxCrossSize, divLayoutParams.m123699h());
        } else {
            m122682T(child, heightMeasureSpec, child.getMeasuredWidth());
            m122693f0(heightMeasureSpec, child.getMeasuredHeight() + divLayoutParams.m123699h());
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m122695l(View child, int widthMeasureSpec) {
        if (m122667E(child, widthMeasureSpec)) {
            return;
        }
        int i3 = this.totalLength;
        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        this.totalLength = m122708z(i3, ((DivLayoutParams) layoutParams).m123694c());
    }

    /* JADX INFO: renamed from: m */
    private final void m122696m(int widthMeasureSpec, int heightMeasureSpec) {
        if (ViewsKt.m122728e(widthMeasureSpec)) {
            this.hasDefinedCrossSize = true;
            return;
        }
        if (this.maxCrossSize == 0) {
            for (View view : this.crossMatchParentChildren) {
                m122680R(view, widthMeasureSpec, heightMeasureSpec, true, m122666D(view, heightMeasureSpec));
                this.skippedMatchParentChildren.remove(view);
            }
            return;
        }
        this.hasDefinedCrossSize = true;
        for (View view2 : this.crossMatchParentChildren) {
            int i3 = this.maxCrossSize;
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
            this.maxCrossSize = Math.max(i3, ((DivLayoutParams) layoutParams).m123694c());
        }
        Iterator it = this.crossMatchParentChildren.iterator();
        while (it.hasNext()) {
            m122677O((View) it.next(), heightMeasureSpec);
        }
    }

    /* JADX INFO: renamed from: n */
    private final Unit m122697n(Canvas canvas, int left, int top, int right, int bottom) {
        Drawable drawable = this.dividerDrawable;
        if (drawable == null) {
            return null;
        }
        float f3 = (left + right) / 2.0f;
        float f4 = (top + bottom) / 2.0f;
        float f5 = this.dividerWidth / 2.0f;
        float f6 = this.dividerHeight / 2.0f;
        drawable.setBounds((int) (f3 - f5), (int) (f4 - f6), (int) (f3 + f5), (int) (f4 + f6));
        drawable.draw(canvas);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: o */
    private final void m122698o(Canvas canvas) {
        int paddingLeft;
        int edgeDividerOffset;
        int width;
        int edgeDividerOffset2;
        int i3;
        int i4;
        boolean zM120822f = com.yandex.div.core.util.ViewsKt.m120822f(this);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View child = getChildAt(i5);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                if (m122664B(i5)) {
                    int iM122702t = m122702t(i5);
                    if (zM120822f) {
                        int right = child.getRight();
                        ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                        i4 = right + ((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams)).rightMargin + this.dividerMarginLeft + iM122702t;
                    } else {
                        int left = child.getLeft();
                        ViewGroup.LayoutParams layoutParams2 = child.getLayoutParams();
                        Intrinsics.m151742h(layoutParams2, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                        i4 = (((left - ((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams2)).leftMargin) - this.dividerWidth) - this.dividerMarginRight) - iM122702t;
                    }
                    m122701r(canvas, i4);
                }
            }
        }
        if (m122664B(getChildCount())) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt != null || !zM120822f) {
                if (childAt == null) {
                    width = ((getWidth() - getPaddingRight()) - this.dividerWidth) - this.dividerMarginRight;
                    edgeDividerOffset2 = this.offsetsHolder.getEdgeDividerOffset();
                } else if (zM120822f) {
                    int left2 = childAt.getLeft();
                    ViewGroup.LayoutParams layoutParams3 = childAt.getLayoutParams();
                    Intrinsics.m151742h(layoutParams3, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                    width = ((left2 - ((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams3)).leftMargin) - this.dividerWidth) - this.dividerMarginRight;
                    edgeDividerOffset2 = this.offsetsHolder.getEdgeDividerOffset();
                } else {
                    int right2 = childAt.getRight();
                    ViewGroup.LayoutParams layoutParams4 = childAt.getLayoutParams();
                    Intrinsics.m151742h(layoutParams4, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                    paddingLeft = right2 + ((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams4)).rightMargin + this.dividerMarginLeft;
                    edgeDividerOffset = this.offsetsHolder.getEdgeDividerOffset();
                }
                i3 = width - edgeDividerOffset2;
                m122701r(canvas, i3);
            }
            paddingLeft = getPaddingLeft() + this.dividerMarginLeft;
            edgeDividerOffset = this.offsetsHolder.getEdgeDividerOffset();
            i3 = paddingLeft + edgeDividerOffset;
            m122701r(canvas, i3);
        }
    }

    /* JADX INFO: renamed from: p */
    private final void m122699p(Canvas canvas) {
        int height;
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View child = getChildAt(i3);
            if (child.getVisibility() != 8) {
                Intrinsics.m151743i(child, "child");
                if (m122664B(i3)) {
                    int top = child.getTop();
                    ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                    Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                    m122700q(canvas, (((top - ((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams)).topMargin) - this.dividerHeight) - this.dividerMarginBottom) - m122702t(i3));
                }
            }
        }
        if (m122664B(getChildCount())) {
            View childAt = getChildAt(getChildCount() - 1);
            if (childAt != null) {
                int bottom = childAt.getBottom();
                ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                Intrinsics.m151742h(layoutParams2, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
                height = bottom + ((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams2)).bottomMargin + this.dividerMarginTop + this.offsetsHolder.getEdgeDividerOffset();
            } else {
                height = (((getHeight() - getPaddingBottom()) - this.dividerHeight) - this.dividerMarginBottom) - this.offsetsHolder.getEdgeDividerOffset();
            }
            m122700q(canvas, height);
        }
    }

    /* JADX INFO: renamed from: q */
    private final void m122700q(Canvas canvas, int top) {
        m122697n(canvas, getPaddingLeft() + this.dividerMarginLeft, top, (getWidth() - getPaddingRight()) - this.dividerMarginRight, top + this.dividerHeight);
    }

    /* JADX INFO: renamed from: r */
    private final Unit m122701r(Canvas canvas, int left) {
        return m122697n(canvas, left, getPaddingTop() + this.dividerMarginTop, left + this.dividerWidth, (getHeight() - getPaddingBottom()) - this.dividerMarginBottom);
    }

    /* JADX INFO: renamed from: t */
    private final int m122702t(int index) {
        return index == this.firstVisibleChildIndex ? this.offsetsHolder.getEdgeDividerOffset() : (int) (this.offsetsHolder.getSpaceBetweenChildren() / 2);
    }

    /* JADX INFO: renamed from: u */
    private final float m122703u(DivLayoutParams divLayoutParams) {
        return m122705w(divLayoutParams.getHorizontalWeight(), ((ViewGroup.MarginLayoutParams) divLayoutParams).width);
    }

    /* JADX INFO: renamed from: v */
    private final float m122704v(DivLayoutParams divLayoutParams) {
        return m122705w(divLayoutParams.getVerticalWeight(), ((ViewGroup.MarginLayoutParams) divLayoutParams).height);
    }

    /* JADX INFO: renamed from: w */
    private final float m122705w(float weight, int size) {
        if (weight > 0.0f) {
            return weight;
        }
        return size == -1 ? 1.0f : 0.0f;
    }

    /* JADX INFO: renamed from: x */
    private final int m122706x(int delta, int spec) {
        int i3;
        if (delta >= 0 || (i3 = this.totalMatchParentLength) <= 0) {
            return (delta < 0 || !ViewsKt.m122728e(spec)) ? delta : delta + this.totalMatchParentLength;
        }
        return RangesKt.m151903d(delta + i3, 0);
    }

    /* JADX INFO: renamed from: y */
    private final int m122707y(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        return ((DivLayoutParams) layoutParams).getMaxHeight();
    }

    /* JADX INFO: renamed from: z */
    private final int m122708z(int current, int additional) {
        return Math.max(current, additional + current);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m122709d0(int left, int top, int right, int bottom) {
        this.dividerMarginLeft = left;
        this.dividerMarginRight = right;
        this.dividerMarginTop = top;
        this.dividerMarginBottom = bottom;
        requestLayout();
    }

    public float getAspectRatio() {
        return ((Number) this.aspectRatio.getValue(this, f134258D[1])).floatValue();
    }

    @Override // android.view.View
    public int getBaseline() {
        if (!m122668F()) {
            int i3 = this.maxBaselineAscent;
            return i3 != -1 ? i3 + getPaddingTop() : super.getBaseline();
        }
        View childAt = getChildAt(0);
        if (childAt == null) {
            return super.getBaseline();
        }
        int baseline = childAt.getBaseline();
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.yandex.div.internal.widget.DivLayoutParams");
        return baseline + ((ViewGroup.MarginLayoutParams) ((DivLayoutParams) layoutParams)).topMargin + getPaddingTop();
    }

    @Nullable
    public final Drawable getDividerDrawable() {
        return this.dividerDrawable;
    }

    public final int getOrientation() {
        return ((Number) this.orientation.getValue(this, f134258D[0])).intValue();
    }

    public final int getShowDividers() {
        return ((Number) this.showDividers.getValue(this, f134258D[2])).intValue();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.m151744j(canvas, "canvas");
        if (this.dividerDrawable == null) {
            return;
        }
        if (m122668F()) {
            m122699p(canvas);
        } else {
            m122698o(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l2, int t2, int r2, int b3) {
        if (m122668F()) {
            m122670H(l2, t2, r2, b3);
        } else {
            m122669G(l2, t2, r2, b3);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i3;
        this.totalLength = 0;
        this.maxCrossSize = 0;
        this.totalConstrainedLength = 0;
        this.totalMatchParentLength = 0;
        this.totalWeight = 0.0f;
        this.childMeasuredState = 0;
        this.hasDefinedCrossSize = false;
        Iterator f180295a = ViewGroupKt.m28099b(this).getF180295a();
        int i4 = 0;
        while (true) {
            i3 = -1;
            if (!f180295a.hasNext()) {
                i4 = -1;
                break;
            }
            Object next = f180295a.next();
            if (i4 < 0) {
                kotlin.collections.CollectionsKt.m151052x();
            }
            if (!(((View) next).getVisibility() == 8)) {
                break;
            } else {
                i4++;
            }
        }
        this.firstVisibleChildIndex = i4;
        int i5 = 0;
        for (Object obj : ViewGroupKt.m28099b(this)) {
            if (i5 < 0) {
                kotlin.collections.CollectionsKt.m151052x();
            }
            if (!(((View) obj).getVisibility() == 8)) {
                i3 = i5;
            }
            i5++;
        }
        this.lastVisibleChildIndex = i3;
        if (m122668F()) {
            m122679Q(widthMeasureSpec, heightMeasureSpec);
        } else {
            m122675M(widthMeasureSpec, heightMeasureSpec);
        }
        this.constrainedChildren.clear();
        this.crossMatchParentChildren.clear();
        this.skippedMatchParentChildren.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.yandex.div.internal.widget.DivViewGroup, android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public DivLayoutParams generateDefaultLayoutParams() {
        return m122668F() ? new DivLayoutParams(-1, -2) : new DivLayoutParams(-2, -2);
    }

    @Override // com.yandex.div.core.widget.AspectView
    public void setAspectRatio(float f3) {
        this.aspectRatio.setValue(this, f134258D[1], Float.valueOf(f3));
    }

    public final void setDividerDrawable(@Nullable Drawable drawable) {
        if (Intrinsics.m151739e(this.dividerDrawable, drawable)) {
            return;
        }
        this.dividerDrawable = drawable;
        this.dividerWidth = drawable != null ? drawable.getIntrinsicWidth() : 0;
        this.dividerHeight = drawable != null ? drawable.getIntrinsicHeight() : 0;
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public final void setOrientation(int i3) {
        this.orientation.setValue(this, f134258D[0], Integer.valueOf(i3));
    }

    public final void setShowDividers(int i3) {
        this.showDividers.setValue(this, f134258D[2], Integer.valueOf(i3));
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
