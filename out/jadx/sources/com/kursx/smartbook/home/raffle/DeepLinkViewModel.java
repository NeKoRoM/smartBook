package com.kursx.smartbook.home.raffle;

import androidx.p504lifecycle.ViewModel;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@HiltViewModel
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/home/raffle/DeepLinkViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;", "receiveRaffles", "<init>", "(Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;)V", "c", "Lcom/kursx/smartbook/home/raffle/ReceiveRaffles;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DeepLinkViewModel extends ViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ReceiveRaffles receiveRaffles;

    public DeepLinkViewModel(ReceiveRaffles receiveRaffles) {
        Intrinsics.m151744j(receiveRaffles, "receiveRaffles");
        this.receiveRaffles = receiveRaffles;
    }
}
