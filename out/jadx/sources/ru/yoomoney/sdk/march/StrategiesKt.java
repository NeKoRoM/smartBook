package ru.yoomoney.sdk.march;

import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a¯\u0001\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042,\u0010\t\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u00062\u0006\u0010\n\u001a\u00028\u000028\u0010\f\u001a4\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a¯\u0001\u0010\u0010\u001a\u00020\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042,\u0010\t\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u00062\u0006\u0010\n\u001a\u00028\u000028\u0010\f\u001a4\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0081\u0001\u0010\u0015\u001a\u00020\r\"\b\b\u0000\u0010\u0002*\u00020\u00002\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00062,\u0010\u0014\u001a(\b\u0001\u0012\u000e\u0012\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a£\u0001\u0010\u001d\u001a\u00020\r\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\b\b\u0002\u0010\u0003*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172,\u0010\u0005\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u00042\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00062\u0018\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b0\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e*¼\u0001\u0010#\u001a\u0004\b\u0000\u0010\u0001\u001a\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0002\u0010\u0003\"R\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u000b2R\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u000b*Ó\u0003\u0010)\u001a\u0004\b\u0000\u0010\u0001\u001a\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0002\u0010\u0003\"ª\u0001\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(%\u00129\u00127\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\t\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(&\u0012%\u0012#\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002`'¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b((\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000$2\u008f\u0002\b\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(%\u00129\u00127\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\t\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(&\u0012\u0089\u0001\u0012\u0086\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(!\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\"\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u000bj#\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002`'¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b((¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b((\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000$*°\u0003\u0010+\u001a\u0004\b\u0000\u0010\u0001\u001a\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0002\u0010\u0003\"Ë\u0001\b\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u0018\u00129\u00127\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u0005\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u0019¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001a\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00020\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001b\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b0\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000*2Ë\u0001\b\u0001\u0012\u0013\u0012\u00110\u0017¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u0018\u00129\u00127\u0012$\u0012\"\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b\u0012\u0006\u0012\u0004\u0018\u00018\u00020\u00070\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u0005\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u0019¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001a\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00020\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001b\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b0\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000**z\u0010-\u001a\u0004\b\u0000\u0010\u0002\"7\b\u0001\u0012\u001d\u0012\u001b\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000b27\b\u0001\u0012\u001d\u0012\u001b\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000b*Ý\u0002\u00101\u001a\u0004\b\u0000\u0010\u0002\"\u0090\u0001\b\u0001\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001c\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(.\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u0000`/¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(0\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000$2¿\u0001\b\u0001\u0012%\u0012#\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b0\u0004¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\u001c\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(\t\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00110\u0006¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(.\u0012H\u0012F\b\u0001\u0012\u001d\u0012\u001b\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(,\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000b¢\u0006\f\b\u001f\u0012\b\b \u0012\u0004\b\b(0\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00000$\u0082\u0002\u0004\n\u0002\b\u0019¨\u00062"}, m150671d2 = {"", "STATE", "ACTION", "EFFECT", "Lkotlinx/coroutines/channels/ReceiveChannel;", "input", "Lkotlinx/coroutines/channels/SendChannel;", "Lkotlin/Triple;", "Lru/yoomoney/sdk/march/Command;", "output", "initial", "Lkotlin/Function2;", "businessLogic", "", "a", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "exceptions", "Lkotlin/coroutines/Continuation;", "commandExecutor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CoroutineDispatcher;", "businessLogicDispatcher", "Lkotlin/Function1;", "sendState", "effects", "commands", "c", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/channels/SendChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/ParameterName;", "name", "state", "action", "BusinessLogic", "Lkotlin/Function5;", "actions", "initialState", "Lru/yoomoney/sdk/march/BusinessLogic;", "logic", "BusinessLogicExecutionStrategy", "Lkotlin/Function6;", "BusinessLogicResultDeliveryStrategy", InterfaceC14040f.b.COMMAND, "CommandProcessor", "errors", "Lru/yoomoney/sdk/march/CommandProcessor;", "commandProcessor", "CommandProcessorExecutionStrategy", "march_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StrategiesKt {
    /* JADX WARN: Code duplicated, block: B:19:0x0071 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0099  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0099 -> B:27:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: a */
    public static final java.lang.Object m167271a(kotlinx.coroutines.channels.ReceiveChannel r6, kotlinx.coroutines.channels.SendChannel r7, java.lang.Object r8, kotlin.jvm.functions.Function2 r9, kotlin.coroutines.Continuation r10) {
        /*
            boolean r0 = r10 instanceof ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV1$1
            if (r0 == 0) goto L13
            r0 = r10
            ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV1$1 r0 = (ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV1$1) r0
            int r1 = r0.f194268q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f194268q = r1
            goto L18
        L13:
            ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV1$1 r0 = new ru.yoomoney.sdk.march.StrategiesKt$BusinessLogicExecutionStrategyV1$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f194267p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
            int r2 = r0.f194268q
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L5a
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r6 = r0.f194266o
            java.lang.Object r7 = r0.f194265n
            kotlinx.coroutines.channels.ChannelIterator r7 = (kotlinx.coroutines.channels.ChannelIterator) r7
            java.lang.Object r8 = r0.f194264m
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = r0.f194263l
            kotlinx.coroutines.channels.SendChannel r9 = (kotlinx.coroutines.channels.SendChannel) r9
            kotlin.ResultKt.m150695b(r10)
            goto L9d
        L3b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L43:
            java.lang.Object r6 = r0.f194266o
            kotlinx.coroutines.channels.ChannelIterator r6 = (kotlinx.coroutines.channels.ChannelIterator) r6
            java.lang.Object r7 = r0.f194265n
            java.lang.Object r8 = r0.f194264m
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = r0.f194263l
            kotlinx.coroutines.channels.SendChannel r9 = (kotlinx.coroutines.channels.SendChannel) r9
            kotlin.ResultKt.m150695b(r10)
            r5 = r7
            r7 = r6
            r6 = r9
            r9 = r8
            r8 = r5
            goto L75
        L5a:
            kotlin.ResultKt.m150695b(r10)
            kotlinx.coroutines.channels.ChannelIterator r6 = r6.iterator()
        L61:
            r0.f194263l = r7
            r0.f194264m = r9
            r0.f194265n = r8
            r0.f194266o = r6
            r0.f194268q = r4
            java.lang.Object r10 = r6.mo158840a(r0)
            if (r10 != r1) goto L72
            return r1
        L72:
            r5 = r7
            r7 = r6
            r6 = r5
        L75:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto La9
            java.lang.Object r10 = r7.next()
            java.lang.Object r8 = r9.invoke(r8, r10)
            r10 = r8
            kotlin.Triple r10 = (kotlin.Triple) r10
            r0.f194263l = r6
            r0.f194264m = r9
            r0.f194265n = r7
            r0.f194266o = r8
            r0.f194268q = r3
            java.lang.Object r10 = r6.mo147631H(r10, r0)
            if (r10 != r1) goto L99
            return r1
        L99:
            r5 = r9
            r9 = r6
            r6 = r8
            r8 = r5
        L9d:
            kotlin.Triple r6 = (kotlin.Triple) r6
            java.lang.Object r6 = r6.m150701f()
            r5 = r8
            r8 = r6
            r6 = r7
            r7 = r9
            r9 = r5
            goto L61
        La9:
            kotlin.Unit r6 = kotlin.Unit.f175455a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.march.StrategiesKt.m167271a(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, java.lang.Object, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m167272b(ReceiveChannel receiveChannel, SendChannel sendChannel, Object obj, Function2 function2, Continuation continuation) {
        StrategiesKt$BusinessLogicExecutionStrategyV2$1 strategiesKt$BusinessLogicExecutionStrategyV2$1;
        if (continuation instanceof StrategiesKt$BusinessLogicExecutionStrategyV2$1) {
            strategiesKt$BusinessLogicExecutionStrategyV2$1 = (StrategiesKt$BusinessLogicExecutionStrategyV2$1) continuation;
            int i3 = strategiesKt$BusinessLogicExecutionStrategyV2$1.f194274q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                strategiesKt$BusinessLogicExecutionStrategyV2$1.f194274q = i3 - Integer.MIN_VALUE;
            } else {
                strategiesKt$BusinessLogicExecutionStrategyV2$1 = new StrategiesKt$BusinessLogicExecutionStrategyV2$1(continuation);
            }
        } else {
            strategiesKt$BusinessLogicExecutionStrategyV2$1 = new StrategiesKt$BusinessLogicExecutionStrategyV2$1(continuation);
        }
        Object objMo158816G = strategiesKt$BusinessLogicExecutionStrategyV2$1.f194273p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = strategiesKt$BusinessLogicExecutionStrategyV2$1.f194274q;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    function2 = (Function2) strategiesKt$BusinessLogicExecutionStrategyV2$1.f194272o;
                    obj = strategiesKt$BusinessLogicExecutionStrategyV2$1.f194271n;
                    sendChannel = (SendChannel) strategiesKt$BusinessLogicExecutionStrategyV2$1.f194270m;
                    receiveChannel = (ReceiveChannel) strategiesKt$BusinessLogicExecutionStrategyV2$1.f194269l;
                    ResultKt.m150695b(objMo158816G);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(objMo158816G);
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(objMo158816G);
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194269l = receiveChannel;
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194270m = sendChannel;
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194271n = obj;
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194272o = function2;
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194274q = 1;
            objMo158816G = receiveChannel.mo158816G(strategiesKt$BusinessLogicExecutionStrategyV2$1);
            if (objMo158816G == objF) {
                return objF;
            }
            StrategiesKt$BusinessLogicExecutionStrategyV2$2 strategiesKt$BusinessLogicExecutionStrategyV2$2 = new StrategiesKt$BusinessLogicExecutionStrategyV2$2(obj, objMo158816G, function2, sendChannel, receiveChannel, null);
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194269l = null;
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194270m = null;
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194271n = null;
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194272o = null;
            strategiesKt$BusinessLogicExecutionStrategyV2$1.f194274q = 2;
            if (CoroutineScopeKt.m158413g(strategiesKt$BusinessLogicExecutionStrategyV2$2, strategiesKt$BusinessLogicExecutionStrategyV2$1) == objF) {
                return objF;
            }
        } catch (ClosedReceiveChannelException unused) {
        }
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x00f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:27:0x010d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0140 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0141  */
    /* JADX WARN: Code duplicated, block: B:33:0x0155  */
    /* JADX WARN: Code duplicated, block: B:35:0x015c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0176 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0177  */
    /* JADX WARN: Code duplicated, block: B:40:0x0181  */
    /* JADX WARN: Code duplicated, block: B:43:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x019f  */
    /* JADX WARN: Code duplicated, block: B:46:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x019f -> B:45:0x01a6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: c */
    public static final java.lang.Object m167273c(kotlinx.coroutines.CoroutineDispatcher r19, kotlinx.coroutines.channels.ReceiveChannel r20, kotlin.jvm.functions.Function1 r21, kotlinx.coroutines.channels.SendChannel r22, kotlinx.coroutines.channels.SendChannel r23, kotlin.coroutines.Continuation r24) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.march.StrategiesKt.m167273c(kotlinx.coroutines.CoroutineDispatcher, kotlinx.coroutines.channels.ReceiveChannel, kotlin.jvm.functions.Function1, kotlinx.coroutines.channels.SendChannel, kotlinx.coroutines.channels.SendChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00da A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #1 {all -> 0x0068, blocks: (B:36:0x00d6, B:38:0x00da, B:47:0x0111, B:18:0x0063), top: B:63:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x0109 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x010a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0110  */
    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0143  */
    /* JADX WARN: Code duplicated, block: B:58:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public static final java.lang.Object m167274d(kotlinx.coroutines.channels.ReceiveChannel r10, kotlinx.coroutines.channels.SendChannel r11, kotlinx.coroutines.channels.SendChannel r12, kotlin.jvm.functions.Function2 r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.yoomoney.sdk.march.StrategiesKt.m167274d(kotlinx.coroutines.channels.ReceiveChannel, kotlinx.coroutines.channels.SendChannel, kotlinx.coroutines.channels.SendChannel, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
