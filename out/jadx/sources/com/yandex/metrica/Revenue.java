package com.yandex.metrica;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.impl.p356ob.C20952qo;
import com.yandex.metrica.impl.p356ob.C20979ro;
import com.yandex.metrica.impl.p356ob.InterfaceC21060uo;
import java.util.Currency;

/* JADX INFO: loaded from: classes12.dex */
public class Revenue {

    @NonNull
    public final Currency currency;

    @Nullable
    public final String payload;

    @Nullable
    @Deprecated
    public final Double price;

    @Nullable
    public final Long priceMicros;

    @Nullable
    public final String productID;

    @Nullable
    public final Integer quantity;

    @Nullable
    public final Receipt receipt;

    /* JADX INFO: loaded from: classes13.dex */
    public static class Builder {

        /* JADX INFO: renamed from: h */
        private static final InterfaceC21060uo f144499h = new C20979ro(new C20952qo("revenue currency"));

        /* JADX INFO: renamed from: a */
        Double f144500a;

        /* JADX INFO: renamed from: b */
        Long f144501b;

        /* JADX INFO: renamed from: c */
        Currency f144502c;

        /* JADX INFO: renamed from: d */
        Integer f144503d;

        /* JADX INFO: renamed from: e */
        String f144504e;

        /* JADX INFO: renamed from: f */
        String f144505f;

        /* JADX INFO: renamed from: g */
        Receipt f144506g;

        Builder(double d3, Currency currency) {
            ((C20979ro) f144499h).mo130566a(currency);
            this.f144500a = Double.valueOf(d3);
            this.f144502c = currency;
        }

        Builder(long j3, Currency currency) {
            ((C20979ro) f144499h).mo130566a(currency);
            this.f144501b = Long.valueOf(j3);
            this.f144502c = currency;
        }

        @NonNull
        public Revenue build() {
            return new Revenue(this);
        }

        @NonNull
        public Builder withPayload(@Nullable String str) {
            this.f144505f = str;
            return this;
        }

        @NonNull
        public Builder withProductID(@Nullable String str) {
            this.f144504e = str;
            return this;
        }

        @NonNull
        public Builder withQuantity(@Nullable Integer num) {
            this.f144503d = num;
            return this;
        }

        @NonNull
        public Builder withReceipt(@Nullable Receipt receipt) {
            this.f144506g = receipt;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class Receipt {

        @Nullable
        public final String data;

        @Nullable
        public final String signature;

        /* JADX INFO: loaded from: classes.dex */
        public static class Builder {

            /* JADX INFO: renamed from: a */
            private String f144507a;

            /* JADX INFO: renamed from: b */
            private String f144508b;

            Builder() {
            }

            @NonNull
            public Receipt build() {
                return new Receipt(this);
            }

            @NonNull
            public Builder withData(@Nullable String str) {
                this.f144507a = str;
                return this;
            }

            @NonNull
            public Builder withSignature(@Nullable String str) {
                this.f144508b = str;
                return this;
            }
        }

        private Receipt(Builder builder) {
            this.data = builder.f144507a;
            this.signature = builder.f144508b;
        }

        @NonNull
        public static Builder newBuilder() {
            return new Builder();
        }
    }

    private Revenue(Builder builder) {
        this.price = builder.f144500a;
        this.priceMicros = builder.f144501b;
        this.currency = builder.f144502c;
        this.quantity = builder.f144503d;
        this.productID = builder.f144504e;
        this.payload = builder.f144505f;
        this.receipt = builder.f144506g;
    }

    @NonNull
    @Deprecated
    public static Builder newBuilder(double d3, @NonNull Currency currency) {
        return new Builder(d3, currency);
    }

    @NonNull
    public static Builder newBuilderWithMicros(long j3, @NonNull Currency currency) {
        return new Builder(j3, currency);
    }
}
