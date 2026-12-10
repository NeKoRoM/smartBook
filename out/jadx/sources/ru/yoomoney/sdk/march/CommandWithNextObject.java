package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003R\u0014\u0010\u0007\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Lru/yoomoney/sdk/march/CommandWithNextObject;", "", "ACTION", "Lru/yoomoney/sdk/march/Command;", "", "a", "Ljava/lang/Object;", "nextActionObject", "march_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class CommandWithNextObject<ACTION> implements Command<Unit, ACTION> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Object nextActionObject;
}
