package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KFunction;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0000*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/march/CommandWithReflectionNextAction;", "", "R", "ACTION", "Lru/yoomoney/sdk/march/Command;", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class CommandWithReflectionNextAction<R, ACTION> implements Command<R, ACTION> {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.march.CommandWithReflectionNextAction$2 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0002 \u0000*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {"<anonymous>", "ACTION", "R", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    final class C278832 extends Lambda implements Function1<Object, Object> {

        /* JADX INFO: renamed from: g */
        final /* synthetic */ KFunction f194195g;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object it) {
            Intrinsics.m151744j(it, "it");
            return this.f194195g.call(it);
        }
    }
}
