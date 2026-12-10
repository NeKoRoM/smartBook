package com.arkivanov.decompose.router.children;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/arkivanov/decompose/router/children/SimpleChildNavState;", "", "C", "Lcom/arkivanov/decompose/router/children/ChildNavState;", "configuration", "Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "status", "<init>", "(Ljava/lang/Object;Lcom/arkivanov/decompose/router/children/ChildNavState$Status;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "getStatus", "()Lcom/arkivanov/decompose/router/children/ChildNavState$Status;", "decompose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final /* data */ class SimpleChildNavState<C> implements ChildNavState<C> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Object configuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final ChildNavState.Status status;

    public SimpleChildNavState(Object configuration, ChildNavState.Status status) {
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(status, "status");
        this.configuration = configuration;
        this.status = status;
    }

    @Override // com.arkivanov.decompose.router.children.ChildNavState
    /* JADX INFO: renamed from: a, reason: from getter */
    public Object getConfiguration() {
        return this.configuration;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SimpleChildNavState)) {
            return false;
        }
        SimpleChildNavState simpleChildNavState = (SimpleChildNavState) other;
        return Intrinsics.m151739e(this.configuration, simpleChildNavState.configuration) && this.status == simpleChildNavState.status;
    }

    @Override // com.arkivanov.decompose.router.children.ChildNavState
    public ChildNavState.Status getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.configuration.hashCode() * 31) + this.status.hashCode();
    }

    public String toString() {
        return "SimpleChildNavState(configuration=" + this.configuration + ", status=" + this.status + ')';
    }
}
