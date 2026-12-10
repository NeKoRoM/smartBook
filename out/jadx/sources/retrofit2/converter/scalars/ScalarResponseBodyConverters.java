package retrofit2.converter.scalars;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes13.dex */
final class ScalarResponseBodyConverters {

    static final class BooleanResponseBodyConverter implements Converter<ResponseBody, Boolean> {

        /* JADX INFO: renamed from: a */
        static final BooleanResponseBodyConverter f187840a = new BooleanResponseBodyConverter();

        BooleanResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean convert(ResponseBody responseBody) {
            return Boolean.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class ByteResponseBodyConverter implements Converter<ResponseBody, Byte> {

        /* JADX INFO: renamed from: a */
        static final ByteResponseBodyConverter f187841a = new ByteResponseBodyConverter();

        ByteResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Byte convert(ResponseBody responseBody) {
            return Byte.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class CharacterResponseBodyConverter implements Converter<ResponseBody, Character> {

        /* JADX INFO: renamed from: a */
        static final CharacterResponseBodyConverter f187842a = new CharacterResponseBodyConverter();

        CharacterResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character convert(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            if (strString.length() == 1) {
                return Character.valueOf(strString.charAt(0));
            }
            throw new IOException("Expected body of length 1 for Character conversion but was " + strString.length());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class DoubleResponseBodyConverter implements Converter<ResponseBody, Double> {

        /* JADX INFO: renamed from: a */
        static final DoubleResponseBodyConverter f187843a = new DoubleResponseBodyConverter();

        DoubleResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Double convert(ResponseBody responseBody) {
            return Double.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class FloatResponseBodyConverter implements Converter<ResponseBody, Float> {

        /* JADX INFO: renamed from: a */
        static final FloatResponseBodyConverter f187844a = new FloatResponseBodyConverter();

        FloatResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float convert(ResponseBody responseBody) {
            return Float.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class IntegerResponseBodyConverter implements Converter<ResponseBody, Integer> {

        /* JADX INFO: renamed from: a */
        static final IntegerResponseBodyConverter f187845a = new IntegerResponseBodyConverter();

        IntegerResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer convert(ResponseBody responseBody) {
            return Integer.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class LongResponseBodyConverter implements Converter<ResponseBody, Long> {

        /* JADX INFO: renamed from: a */
        static final LongResponseBodyConverter f187846a = new LongResponseBodyConverter();

        LongResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long convert(ResponseBody responseBody) {
            return Long.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class ShortResponseBodyConverter implements Converter<ResponseBody, Short> {

        /* JADX INFO: renamed from: a */
        static final ShortResponseBodyConverter f187847a = new ShortResponseBodyConverter();

        ShortResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Short convert(ResponseBody responseBody) {
            return Short.valueOf(responseBody.string());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class StringResponseBodyConverter implements Converter<ResponseBody, String> {

        /* JADX INFO: renamed from: a */
        static final StringResponseBodyConverter f187848a = new StringResponseBodyConverter();

        StringResponseBodyConverter() {
        }

        @Override // retrofit2.Converter
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String convert(ResponseBody responseBody) {
            return responseBody.string();
        }
    }
}
