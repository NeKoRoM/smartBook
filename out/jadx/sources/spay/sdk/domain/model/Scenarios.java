package spay.sdk.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lspay/sdk/domain/model/Scenarios;", "", "()V", "AutoPayScenario", "ManualPayScenario", "Lspay/sdk/domain/model/Scenarios$AutoPayScenario;", "Lspay/sdk/domain/model/Scenarios$ManualPayScenario;", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class Scenarios {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lspay/sdk/domain/model/Scenarios$AutoPayScenario;", "Lspay/sdk/domain/model/Scenarios;", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class AutoPayScenario extends Scenarios {

        @NotNull
        public static final AutoPayScenario INSTANCE = new AutoPayScenario();

        private AutoPayScenario() {
            super(null);
        }
    }

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, m150671d2 = {"Lspay/sdk/domain/model/Scenarios$ManualPayScenario;", "Lspay/sdk/domain/model/Scenarios;", "()V", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class ManualPayScenario extends Scenarios {

        @NotNull
        public static final ManualPayScenario INSTANCE = new ManualPayScenario();

        private ManualPayScenario() {
            super(null);
        }
    }

    private Scenarios() {
    }

    public /* synthetic */ Scenarios(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
