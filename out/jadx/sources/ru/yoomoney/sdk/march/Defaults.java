package ru.yoomoney.sdk.march;

import android.util.Log;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J»\u0001\u0010\u000f\u001a\u008e\u0001\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012*\u0012(\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\n0\t\u0012\u0004\u0012\u00028\u0000\u00126\u00124\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\n0\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0006*\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u008c\u0001\u0010\u0012\u001at\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t\u0012*\u0012(\b\u0001\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007\"\b\b\u0000\u0010\u0005*\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0010Jø\u0001\u0010\u001d\u001aË\u0001\b\u0001\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u00129\u00127\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\n0\b¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0018\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u0019¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001a\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00020\t¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001b\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b0\t¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0013\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0006*\u00020\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!\"\b\b\u0000\u0010\u0005*\u00020\u00012\u001a\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b\"\u0010#JQ\u0010$\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\n0!\"\b\b\u0000\u0010\u0004*\u00020\u0001\"\b\b\u0001\u0010\u0005*\u00020\u0001\"\b\b\u0002\u0010\u0006*\u00020\u0001¢\u0006\u0004\b$\u0010%JE\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000b0!\"\b\b\u0000\u0010\u0005*\u00020\u00012\u001a\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b&\u0010#J5\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000!\"\u0004\b\u0000\u0010\u00062\u001a\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b'\u0010#J/\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110!2\u001a\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b(\u0010#JO\u0010)\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u0019\"\u0004\b\u0000\u0010\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u00192\u001a\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0004\b)\u0010*JG\u0010.\u001a4\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(,\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u000e0\f2\u0006\u0010+\u001a\u00020\u001f¢\u0006\u0004\b.\u0010/R\"\u00106\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105\u0082\u0002\u0004\n\u0002\b\u0019¨\u00067"}, m150671d2 = {"Lru/yoomoney/sdk/march/Defaults;", "", "<init>", "()V", "STATE", "ACTION", "EFFECT", "Lkotlin/Function5;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lkotlin/jvm/functions/Function5;", "", "e", "Lkotlin/Function6;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlin/ParameterName;", "name", "businessLogicDispatcher", "input", "Lkotlin/Function1;", "sendState", "effects", "commands", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/jvm/functions/Function6;", "", "log", "Lkotlinx/coroutines/channels/Channel;", "a", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/Channel;", "c", "()Lkotlinx/coroutines/channels/Channel;", "f", "g", "h", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function1;", "featureName", "contentTag", "content", "j", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function2;", "", "Z", "i", "()Z", "setLoggingEnable", "(Z)V", "isLoggingEnable", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class Defaults {

    /* JADX INFO: renamed from: a */
    public static final Defaults f194231a = new Defaults();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static boolean isLoggingEnable;

    private Defaults() {
    }

    /* JADX INFO: renamed from: a */
    public final Channel m167232a(final Function2 log) {
        Intrinsics.m151744j(log, "log");
        return new LoggingChannel(ChannelKt.m158891b(-1, null, null, 6, null), new Function1<Object, Unit>() { // from class: ru.yoomoney.sdk.march.Defaults$actionsChannel$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m167243b(Object it) {
                Intrinsics.m151744j(it, "it");
                log.invoke("Action:    ", it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m167243b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final Function5 m167233b() {
        return Defaults$businessLogicExecutionStrategy$1.f194234b;
    }

    /* JADX INFO: renamed from: c */
    public final Channel m167234c() {
        return ChannelKt.m158891b(0, null, null, 6, null);
    }

    /* JADX INFO: renamed from: d */
    public final Function6 m167235d() {
        return Defaults$businessLogicResultDeliveryStrategy$1.f194235b;
    }

    /* JADX INFO: renamed from: e */
    public final Function5 m167236e() {
        return Defaults$commandProcessorExecutionStrategy$1.f194236b;
    }

    /* JADX INFO: renamed from: f */
    public final Channel m167237f(final Function2 log) {
        Intrinsics.m151744j(log, "log");
        return new LoggingChannel(ChannelKt.m158891b(-1, null, null, 6, null), new Function1<Command<?, Object>, Unit>() { // from class: ru.yoomoney.sdk.march.Defaults$commandsChannel$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m167247b(Command command) {
                log.invoke("Command:   ", command);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m167247b((Command) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final Channel m167238g(final Function2 log) {
        Intrinsics.m151744j(log, "log");
        return new LoggingChannel(ChannelKt.m158891b(-1, null, null, 6, null), new Function1<Object, Unit>() { // from class: ru.yoomoney.sdk.march.Defaults$effectsChannel$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m167248b(Object obj) {
                log.invoke("Effect:    ", obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m167248b(obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public final Channel m167239h(final Function2 log) {
        Intrinsics.m151744j(log, "log");
        return new LoggingChannel(ChannelKt.m158891b(-1, null, null, 6, null), new Function1<Throwable, Unit>() { // from class: ru.yoomoney.sdk.march.Defaults$exceptionChannel$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.f175455a;
            }

            public final void invoke(Throwable it) {
                Intrinsics.m151744j(it, "it");
                log.invoke("Exception: ", it);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final boolean m167240i() {
        return isLoggingEnable;
    }

    /* JADX INFO: renamed from: j */
    public final Function2 m167241j(final String featureName) {
        Intrinsics.m151744j(featureName, "featureName");
        return new Function2<String, Object, Unit>() { // from class: ru.yoomoney.sdk.march.Defaults$log$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m167249b(String contentTag, Object obj) {
                Intrinsics.m151744j(contentTag, "contentTag");
                if (Defaults.f194231a.m167240i()) {
                    try {
                        String str = featureName;
                        StringBuilder sb = new StringBuilder();
                        sb.append(contentTag);
                        String string = obj != null ? obj.toString() : null;
                        if (string == null) {
                            string = "";
                        }
                        sb.append(string);
                        Log.d(str, sb.toString());
                    } catch (Throwable th) {
                        Log.e(featureName, "error occurred during log: ", th);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m167249b((String) obj, obj2);
                return Unit.f175455a;
            }
        };
    }

    /* JADX INFO: renamed from: k */
    public final Function1 m167242k(Function1 sendState, final Function2 log) {
        Intrinsics.m151744j(sendState, "sendState");
        Intrinsics.m151744j(log, "log");
        return new LoggingFunction(sendState, new Function1<Object, Unit>() { // from class: ru.yoomoney.sdk.march.Defaults$sendState$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m167250b(Object obj) {
                log.invoke("State:     ", obj);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m167250b(obj);
                return Unit.f175455a;
            }
        });
    }
}
