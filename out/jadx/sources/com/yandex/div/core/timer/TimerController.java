package com.yandex.div.core.timer;

import com.json.C13832nb;
import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.divs.DivActionBinder;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.internal.util.UiThreadHandler;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivTimer;
import java.util.List;
import java.util.Timer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001@B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u001d\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u000eJ\u0015\u0010\u001f\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u0004\u0018\u00010\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001c\u00107\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001c\u00109\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010<\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010>¨\u0006A"}, m150671d2 = {"Lcom/yandex/div/core/timer/TimerController;", "", "Lcom/yandex/div2/DivTimer;", "divTimer", "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "divActionBinder", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "expressionResolver", "<init>", "(Lcom/yandex/div2/DivTimer;Lcom/yandex/div/core/view2/divs/DivActionBinder;Lcom/yandex/div/core/view2/errors/ErrorCollector;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "", TtmlNode.TAG_P, "()V", "", "time", "o", "(J)V", C13832nb.f102296q, "value", CampaignEx.JSON_KEY_AD_Q, "Lcom/yandex/div/core/view2/Div2View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Ljava/util/Timer;", "timer", "l", "(Lcom/yandex/div/core/view2/Div2View;Ljava/util/Timer;)V", "m", "", InterfaceC14040f.b.COMMAND, "j", "(Ljava/lang/String;)V", "a", "Lcom/yandex/div2/DivTimer;", CampaignEx.JSON_KEY_AD_K, "()Lcom/yandex/div2/DivTimer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/divs/DivActionBinder;", "c", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/json/expressions/ExpressionResolver;", "e", "Lcom/yandex/div/core/view2/Div2View;", "div2View", "f", "Ljava/lang/String;", "id", "g", "valueVariable", "", "Lcom/yandex/div2/DivAction;", "h", "Ljava/util/List;", "endActions", "i", "tickActions", "", "Z", "savedForBackground", "Lcom/yandex/div/core/timer/Ticker;", "Lcom/yandex/div/core/timer/Ticker;", "ticker", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class TimerController {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivTimer divTimer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivActionBinder divActionBinder;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ErrorCollector errorCollector;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ExpressionResolver expressionResolver;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Div2View div2View;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final String id;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String valueVariable;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final List endActions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final List tickActions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean savedForBackground;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Ticker ticker;

    public TimerController(DivTimer divTimer, DivActionBinder divActionBinder, ErrorCollector errorCollector, ExpressionResolver expressionResolver) {
        Intrinsics.m151744j(divTimer, "divTimer");
        Intrinsics.m151744j(divActionBinder, "divActionBinder");
        Intrinsics.m151744j(errorCollector, "errorCollector");
        Intrinsics.m151744j(expressionResolver, "expressionResolver");
        this.divTimer = divTimer;
        this.divActionBinder = divActionBinder;
        this.errorCollector = errorCollector;
        this.expressionResolver = expressionResolver;
        String str = divTimer.id;
        this.id = str;
        this.valueVariable = divTimer.valueVariable;
        this.endActions = divTimer.endActions;
        this.tickActions = divTimer.tickActions;
        this.ticker = new Ticker(str, new TimerController$ticker$1(this), new TimerController$ticker$2(this), new TimerController$ticker$3(this), new TimerController$ticker$4(this), errorCollector);
        divTimer.duration.mo124187g(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.timer.TimerController.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m120663b(long j3) {
                TimerController.this.m120657p();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m120663b(((Number) obj).longValue());
                return Unit.f175455a;
            }
        });
        Expression expression = divTimer.tickInterval;
        if (expression != null) {
            expression.mo124187g(expressionResolver, new Function1<Long, Unit>() { // from class: com.yandex.div.core.timer.TimerController.2
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m120664b(long j3) {
                    TimerController.this.m120657p();
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m120664b(((Number) obj).longValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final void m120655n(long time) {
        m120658q(time);
        if (!UiThreadHandler.m123561c()) {
            UiThreadHandler.m123560b().post(new Runnable() { // from class: com.yandex.div.core.timer.TimerController$onEnd$$inlined$executeOnMainThread$1
                @Override // java.lang.Runnable
                public final void run() {
                    Div2View div2View = this.f132317b.div2View;
                    if (div2View != null) {
                        DivActionBinder.m121413B(this.f132317b.divActionBinder, div2View, div2View.getExpressionResolver(), this.f132317b.endActions, "timer", null, 16, null);
                    }
                }
            });
            return;
        }
        Div2View div2View = this.div2View;
        if (div2View != null) {
            DivActionBinder.m121413B(this.divActionBinder, div2View, div2View.getExpressionResolver(), this.endActions, "timer", null, 16, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final void m120656o(long time) {
        m120658q(time);
        if (!UiThreadHandler.m123561c()) {
            UiThreadHandler.m123560b().post(new Runnable() { // from class: com.yandex.div.core.timer.TimerController$onTick$$inlined$executeOnMainThread$1
                @Override // java.lang.Runnable
                public final void run() {
                    Div2View div2View = this.f132318b.div2View;
                    if (div2View != null) {
                        DivActionBinder.m121413B(this.f132318b.divActionBinder, div2View, div2View.getExpressionResolver(), this.f132318b.tickActions, "timer", null, 16, null);
                    }
                }
            });
            return;
        }
        Div2View div2View = this.div2View;
        if (div2View != null) {
            DivActionBinder.m121413B(this.divActionBinder, div2View, div2View.getExpressionResolver(), this.tickActions, "timer", null, 16, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m120657p() {
        Ticker ticker = this.ticker;
        long jLongValue = ((Number) this.divTimer.duration.mo124184c(this.expressionResolver)).longValue();
        Expression expression = this.divTimer.tickInterval;
        ticker.m120633D(jLongValue, expression != null ? Long.valueOf(((Number) expression.mo124184c(this.expressionResolver)).longValue()) : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m120658q(final long value) {
        if (this.valueVariable != null) {
            if (!UiThreadHandler.m123561c()) {
                UiThreadHandler.m123560b().post(new Runnable() { // from class: com.yandex.div.core.timer.TimerController$updateTimerVariable$$inlined$executeOnMainThread$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        Div2View div2View = this.f132319b.div2View;
                        if (div2View != null) {
                            div2View.m121003m0(this.f132319b.valueVariable, String.valueOf(value));
                        }
                    }
                });
                return;
            }
            Div2View div2View = this.div2View;
            if (div2View != null) {
                div2View.m121003m0(this.valueVariable, String.valueOf(value));
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: j */
    public final void m120659j(String command) {
        Intrinsics.m151744j(command, "command");
        switch (command.hashCode()) {
            case -1367724422:
                if (command.equals("cancel")) {
                    this.ticker.m120635h();
                    return;
                }
                break;
            case -934426579:
                if (command.equals(CampaignEx.JSON_NATIVE_VIDEO_RESUME)) {
                    this.ticker.m120642t();
                    return;
                }
                break;
            case 3540994:
                if (command.equals("stop")) {
                    this.ticker.m120632C();
                    return;
                }
                break;
            case 106440182:
                if (command.equals(CampaignEx.JSON_NATIVE_VIDEO_PAUSE)) {
                    this.ticker.m120639p();
                    return;
                }
                break;
            case 108404047:
                if (command.equals("reset")) {
                    this.ticker.m120640q();
                    return;
                }
                break;
            case 109757538:
                if (command.equals("start")) {
                    this.ticker.m120631B();
                    return;
                }
                break;
        }
        this.errorCollector.m122380e(new IllegalArgumentException(command + " is unsupported timer command!"));
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final DivTimer getDivTimer() {
        return this.divTimer;
    }

    /* JADX INFO: renamed from: l */
    public final void m120661l(Div2View view, Timer timer) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(timer, "timer");
        this.div2View = view;
        this.ticker.m120634g(timer);
        if (this.savedForBackground) {
            this.ticker.m120641s(true);
            this.savedForBackground = false;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m120662m() {
        this.div2View = null;
        this.ticker.m120643y();
        this.ticker.m120637k();
        this.savedForBackground = true;
    }
}
