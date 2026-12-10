package com.yandex.div.core.timer;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13832nb;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.errors.ErrorCollector;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u0000 42\u00020\u0001:\u0002YZBi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ/\u0010 \u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\"\u0010\u0010J\u0017\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0010J!\u0010(\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0006¢\u0006\u0004\b*\u0010\u0010J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0010J\u000f\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u0010J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0010J\u000f\u00102\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\u0010J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0010J\u000f\u00104\u001a\u00020\u0006H\u0016¢\u0006\u0004\b4\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00108R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00108R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00108R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010>R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010>R\u0016\u0010C\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010BR\u0016\u0010F\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\"\u0010K\u001a\u00020\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bG\u0010E\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010\u0015R\u0016\u0010M\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010ER$\u0010R\u001a\u0004\u0018\u00010#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010&R\u0018\u0010U\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010TR\u0014\u0010V\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010IR\u0014\u0010W\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010IR\u0014\u0010X\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bD\u0010I¨\u0006["}, m150671d2 = {"Lcom/yandex/div/core/timer/Ticker;", "", "", "name", "Lkotlin/Function1;", "", "", "onInterrupt", "onStart", "onEnd", "onTick", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "r", "()V", "j", "x", IronSourceConstants.EVENTS_DURATION, "u", "(J)V", "interval", "w", "(JJ)V", "v", PglCryptUtils.KEY_MESSAGE, "o", "(Ljava/lang/String;)V", "period", "initialDelay", "Lkotlin/Function0;", "z", "(JJLkotlin/jvm/functions/Function0;)V", "i", "Ljava/util/Timer;", "parentTimer", "g", "(Ljava/util/Timer;)V", CampaignEx.JSON_KEY_AD_K, "D", "(JLjava/lang/Long;)V", "y", "", "fromPreviousPoint", "s", "(Z)V", "B", "C", TtmlNode.TAG_P, "t", "h", CampaignEx.JSON_KEY_AD_Q, "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "Ljava/lang/Long;", "currentDuration", "currentInterval", "Lcom/yandex/div/core/timer/Ticker$State;", "Lcom/yandex/div/core/timer/Ticker$State;", "state", "l", "J", "workTimeFromPrevious", "m", "getStartedAt$div_release", "()J", "setStartedAt$div_release", "startedAt", C13832nb.f102296q, "interruptedAt", "Ljava/util/Timer;", "getTimer", "()Ljava/util/Timer;", "setTimer", "timer", "Ljava/util/TimerTask;", "Ljava/util/TimerTask;", "currentTimerTask", "workTime", "totalWorkTime", "currentTime", "Companion", "State", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public class Ticker {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 onInterrupt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Function1 onStart;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Function1 onEnd;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function1 onTick;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ErrorCollector errorCollector;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Long duration;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Long interval;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Long currentDuration;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Long currentInterval;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private State state;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private long workTimeFromPrevious;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private long startedAt;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private long interruptedAt;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private Timer timer;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private TimerTask currentTimerTask;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/yandex/div/core/timer/Ticker$State;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public enum State {
        STOPPED,
        WORKING,
        PAUSED
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f132289a;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.WORKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f132289a = iArr;
        }
    }

    public Ticker(String name, Function1 onInterrupt, Function1 onStart, Function1 onEnd, Function1 onTick, ErrorCollector errorCollector) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(onInterrupt, "onInterrupt");
        Intrinsics.m151744j(onStart, "onStart");
        Intrinsics.m151744j(onEnd, "onEnd");
        Intrinsics.m151744j(onTick, "onTick");
        this.name = name;
        this.onInterrupt = onInterrupt;
        this.onStart = onStart;
        this.onEnd = onEnd;
        this.onTick = onTick;
        this.errorCollector = errorCollector;
        this.state = State.STOPPED;
        this.startedAt = -1L;
        this.interruptedAt = -1L;
    }

    /* JADX INFO: renamed from: A */
    public static /* synthetic */ void m120615A(Ticker ticker, long j3, long j4, Function0 function0, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupTimer");
        }
        ticker.m120644z(j3, (i3 & 2) != 0 ? j3 : j4, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m120622j() {
        Long l2 = this.duration;
        if (l2 != null) {
            this.onTick.invoke(Long.valueOf(RangesKt.m151908i(m120623m(), l2.longValue())));
        } else {
            this.onTick.invoke(Long.valueOf(m120623m()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final long m120623m() {
        return m120624n() + this.workTimeFromPrevious;
    }

    /* JADX INFO: renamed from: n */
    private final long m120624n() {
        if (this.startedAt == -1) {
            return 0L;
        }
        return m120638l() - this.startedAt;
    }

    /* JADX INFO: renamed from: o */
    private final void m120625o(String message) {
        ErrorCollector errorCollector = this.errorCollector;
        if (errorCollector != null) {
            errorCollector.m122380e(new IllegalArgumentException(message));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m120626r() {
        this.startedAt = -1L;
        this.interruptedAt = -1L;
        this.workTimeFromPrevious = 0L;
    }

    /* JADX INFO: renamed from: u */
    private final void m120627u(final long duration) {
        long jM120623m = duration - m120623m();
        if (jM120623m >= 0) {
            m120615A(this, jM120623m, 0L, new Function0<Unit>() { // from class: com.yandex.div.core.timer.Ticker$runCountDownTimer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m168478invoke();
                    return Unit.f175455a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m168478invoke() {
                    this.f132290g.m120636i();
                    this.f132290g.onEnd.invoke(Long.valueOf(duration));
                    this.f132290g.state = Ticker.State.STOPPED;
                    this.f132290g.m120626r();
                }
            }, 2, null);
        } else {
            this.onEnd.invoke(Long.valueOf(duration));
            m120626r();
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m120628v(long interval) {
        m120644z(interval, interval - (m120623m() % interval), new Function0<Unit>() { // from class: com.yandex.div.core.timer.Ticker$runEndlessTimer$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168479invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168479invoke() {
                this.f132292g.m120622j();
            }
        });
    }

    /* JADX INFO: renamed from: w */
    private final void m120629w(final long duration, final long interval) {
        long jM120623m = interval - (m120623m() % interval);
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.f175968b = (duration / interval) - (m120623m() / interval);
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.yandex.div.core.timer.Ticker$runTickTimer$processTick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168482invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168482invoke() {
                if (longRef.f175968b > 0) {
                    this.onTick.invoke(Long.valueOf(duration));
                }
                this.onEnd.invoke(Long.valueOf(duration));
                this.m120636i();
                this.m120626r();
                this.state = Ticker.State.STOPPED;
            }
        };
        m120644z(interval, jM120623m, new Function0<Unit>() { // from class: com.yandex.div.core.timer.Ticker$runTickTimer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168480invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168480invoke() {
                long jM120623m2 = duration - this.m120623m();
                this.m120622j();
                longRef.f175968b--;
                if (1 > jM120623m2 || jM120623m2 >= interval) {
                    if (jM120623m2 <= 0) {
                        function0.invoke();
                    }
                } else {
                    this.m120636i();
                    Ticker ticker = this;
                    final Function0 function1 = function0;
                    Ticker.m120615A(ticker, jM120623m2, 0L, new Function0<Unit>() { // from class: com.yandex.div.core.timer.Ticker$runTickTimer$1.1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168481invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168481invoke() {
                            function1.invoke();
                        }
                    }, 2, null);
                }
            }
        });
    }

    /* JADX INFO: renamed from: x */
    private final void m120630x() {
        Long l2 = this.currentInterval;
        Long l3 = this.currentDuration;
        if (l2 != null && this.interruptedAt != -1 && m120638l() - this.interruptedAt > l2.longValue()) {
            m120622j();
        }
        if (l2 == null && l3 != null) {
            m120627u(l3.longValue());
            return;
        }
        if (l2 != null && l3 != null) {
            m120629w(l3.longValue(), l2.longValue());
        } else {
            if (l2 == null || l3 != null) {
                return;
            }
            m120628v(l2.longValue());
        }
    }

    /* JADX INFO: renamed from: B */
    public void m120631B() {
        int i3 = WhenMappings.f132289a[this.state.ordinal()];
        if (i3 == 1) {
            m120636i();
            this.currentDuration = this.duration;
            this.currentInterval = this.interval;
            this.state = State.WORKING;
            this.onStart.invoke(Long.valueOf(m120623m()));
            m120630x();
            return;
        }
        if (i3 == 2) {
            m120625o("The timer '" + this.name + "' already working!");
            return;
        }
        if (i3 != 3) {
            return;
        }
        m120625o("The timer '" + this.name + "' paused!");
    }

    /* JADX INFO: renamed from: C */
    public void m120632C() {
        int i3 = WhenMappings.f132289a[this.state.ordinal()];
        if (i3 == 1) {
            m120625o("The timer '" + this.name + "' already stopped!");
            return;
        }
        if (i3 == 2 || i3 == 3) {
            this.state = State.STOPPED;
            this.onEnd.invoke(Long.valueOf(m120623m()));
            m120636i();
            m120626r();
        }
    }

    /* JADX INFO: renamed from: D */
    public void m120633D(long duration, Long interval) {
        this.interval = interval;
        this.duration = duration == 0 ? null : Long.valueOf(duration);
    }

    /* JADX INFO: renamed from: g */
    public void m120634g(Timer parentTimer) {
        Intrinsics.m151744j(parentTimer, "parentTimer");
        this.timer = parentTimer;
    }

    /* JADX INFO: renamed from: h */
    public void m120635h() {
        int i3 = WhenMappings.f132289a[this.state.ordinal()];
        if (i3 == 2 || i3 == 3) {
            this.state = State.STOPPED;
            m120636i();
            this.onInterrupt.invoke(Long.valueOf(m120623m()));
            m120626r();
        }
    }

    /* JADX INFO: renamed from: i */
    protected void m120636i() {
        TimerTask timerTask = this.currentTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.currentTimerTask = null;
    }

    /* JADX INFO: renamed from: k */
    public void m120637k() {
        this.timer = null;
    }

    /* JADX INFO: renamed from: l */
    public long m120638l() {
        return System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: p */
    public void m120639p() {
        int i3 = WhenMappings.f132289a[this.state.ordinal()];
        if (i3 == 1) {
            m120625o("The timer '" + this.name + "' already stopped!");
            return;
        }
        if (i3 == 2) {
            this.state = State.PAUSED;
            this.onInterrupt.invoke(Long.valueOf(m120623m()));
            m120643y();
            this.startedAt = -1L;
            return;
        }
        if (i3 != 3) {
            return;
        }
        m120625o("The timer '" + this.name + "' already paused!");
    }

    /* JADX INFO: renamed from: q */
    public void m120640q() {
        m120635h();
        m120631B();
    }

    /* JADX INFO: renamed from: s */
    public final void m120641s(boolean fromPreviousPoint) {
        if (!fromPreviousPoint) {
            this.interruptedAt = -1L;
        }
        m120630x();
    }

    /* JADX INFO: renamed from: t */
    public void m120642t() {
        int i3 = WhenMappings.f132289a[this.state.ordinal()];
        if (i3 == 1) {
            m120625o("The timer '" + this.name + "' is stopped!");
            return;
        }
        if (i3 != 2) {
            if (i3 != 3) {
                return;
            }
            this.state = State.WORKING;
            m120641s(false);
            return;
        }
        m120625o("The timer '" + this.name + "' already working!");
    }

    /* JADX INFO: renamed from: y */
    public final void m120643y() {
        if (this.startedAt != -1) {
            this.workTimeFromPrevious += m120638l() - this.startedAt;
            this.interruptedAt = m120638l();
            this.startedAt = -1L;
        }
        m120636i();
    }

    /* JADX INFO: renamed from: z */
    protected void m120644z(long period, long initialDelay, final Function0 onTick) {
        Intrinsics.m151744j(onTick, "onTick");
        TimerTask timerTask = this.currentTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
        }
        this.currentTimerTask = new TimerTask() { // from class: com.yandex.div.core.timer.Ticker$setupTimer$$inlined$timerTask$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                onTick.invoke();
            }
        };
        this.startedAt = m120638l();
        Timer timer = this.timer;
        if (timer != null) {
            timer.scheduleAtFixedRate(this.currentTimerTask, initialDelay, period);
        }
    }
}
