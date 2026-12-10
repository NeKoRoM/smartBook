package io.ktor.util.pipeline;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, m150671d2 = {"Lio/ktor/util/pipeline/StackWalkingFailed;", "", "<init>", "()V", "", "a", "ktor-utils"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class StackWalkingFailed {

    /* JADX INFO: renamed from: a */
    public static final StackWalkingFailed f169394a = new StackWalkingFailed();

    private StackWalkingFailed() {
    }

    /* JADX INFO: renamed from: a */
    public final void m148269a() {
        throw new IllegalStateException("Failed to capture stack frame. This is usually happens when a coroutine is running so the frame stack is changing quickly and the coroutine debug agent is unable to capture it concurrently. You may retry running your test to see this particular trace.");
    }
}
