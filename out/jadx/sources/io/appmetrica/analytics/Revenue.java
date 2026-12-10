package io.appmetrica.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.C23352Am;
import io.appmetrica.analytics.impl.C24550wd;
import java.util.Currency;

/* JADX INFO: loaded from: classes4.dex */
public class Revenue {

    @NonNull
    public final Currency currency;

    @Nullable
    public final String payload;
    public final long priceMicros;

    @Nullable
    public final String productID;

    @Nullable
    public final Integer quantity;

    @Nullable
    public final Receipt receipt;

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder {

        /* JADX INFO: renamed from: g */
        private static final C23352Am f162630g = new C23352Am(new C24550wd("revenue currency"));

        /* JADX INFO: renamed from: a */
        final long f162631a;

        /* JADX INFO: renamed from: b */
        final Currency f162632b;

        /* JADX INFO: renamed from: c */
        Integer f162633c;

        /* JADX INFO: renamed from: d */
        String f162634d;

        /* JADX INFO: renamed from: e */
        String f162635e;

        /* JADX INFO: renamed from: f */
        Receipt f162636f;

        private Builder(long j3, Currency currency) {
            f162630g.mo143960a(currency);
            this.f162631a = j3;
            this.f162632b = currency;
        }

        /* synthetic */ Builder(long j3, Currency currency, int i3) {
            this(j3, currency);
        }

        @NonNull
        public Revenue build() {
            return new Revenue(this, 0);
        }

        @NonNull
        public Builder withPayload(@Nullable String str) {
            this.f162635e = str;
            return this;
        }

        @NonNull
        public Builder withProductID(@Nullable String str) {
            this.f162634d = str;
            return this;
        }

        @NonNull
        public Builder withQuantity(@Nullable Integer num) {
            this.f162633c = num;
            return this;
        }

        @NonNull
        public Builder withReceipt(@Nullable Receipt receipt) {
            this.f162636f = receipt;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class Receipt {

        @Nullable
        public final String data;

        @Nullable
        public final String signature;

        /* JADX INFO: loaded from: classes6.dex */
        public static class Builder {

            /* JADX INFO: renamed from: a */
            private String f162637a;

            /* JADX INFO: renamed from: b */
            private String f162638b;

            private Builder() {
            }

            /* synthetic */ Builder(int i3) {
                this();
            }

            @NonNull
            public Receipt build() {
                return new Receipt(this, 0);
            }

            @NonNull
            public Builder withData(@Nullable String str) {
                this.f162637a = str;
                return this;
            }

            @NonNull
            public Builder withSignature(@Nullable String str) {
                this.f162638b = str;
                return this;
            }
        }

        private Receipt(Builder builder) {
            this.data = builder.f162637a;
            this.signature = builder.f162638b;
        }

        /* synthetic */ Receipt(Builder builder, int i3) {
            this(builder);
        }

        @NonNull
        public static Builder newBuilder() {
            return new Builder(0);
        }
    }

    private Revenue(Builder builder) {
        this.priceMicros = builder.f162631a;
        this.currency = builder.f162632b;
        this.quantity = builder.f162633c;
        this.productID = builder.f162634d;
        this.payload = builder.f162635e;
        this.receipt = builder.f162636f;
    }

    /* synthetic */ Revenue(Builder builder, int i3) {
        this(builder);
    }

    @NonNull
    public static Builder newBuilder(long j3, @NonNull Currency currency) {
        return new Builder(j3, currency, 0);
    }
}
