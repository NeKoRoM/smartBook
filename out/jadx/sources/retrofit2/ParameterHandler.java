package retrofit2;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes4.dex */
abstract class ParameterHandler<T> {

    /* JADX INFO: loaded from: classes.dex */
    static final class Body<T> extends ParameterHandler<T> {

        /* JADX INFO: renamed from: a */
        private final Method f187665a;

        /* JADX INFO: renamed from: b */
        private final int f187666b;

        /* JADX INFO: renamed from: c */
        private final Converter f187667c;

        Body(Method method, int i3, Converter converter) {
            this.f187665a = method;
            this.f187666b = i3;
            this.f187667c = converter;
        }

        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: a */
        void mo165477a(RequestBuilder requestBuilder, Object obj) {
            if (obj == null) {
                throw Utils.m165558p(this.f187665a, this.f187666b, "Body parameter value must not be null.", new Object[0]);
            }
            try {
                requestBuilder.m165501l((RequestBody) this.f187667c.convert(obj));
            } catch (IOException e3) {
                throw Utils.m165559q(this.f187665a, e3, this.f187666b, "Unable to convert " + obj + " to RequestBody", new Object[0]);
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class Field<T> extends ParameterHandler<T> {

        /* JADX INFO: renamed from: a */
        private final String f187668a;

        /* JADX INFO: renamed from: b */
        private final Converter f187669b;

        /* JADX INFO: renamed from: c */
        private final boolean f187670c;

        Field(String str, Converter converter, boolean z2) {
            Objects.requireNonNull(str, "name == null");
            this.f187668a = str;
            this.f187669b = converter;
            this.f187670c = z2;
        }

        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: a */
        void mo165477a(RequestBuilder requestBuilder, Object obj) {
            String str;
            if (obj == null || (str = (String) this.f187669b.convert(obj)) == null) {
                return;
            }
            requestBuilder.m165492a(this.f187668a, str, this.f187670c);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class FieldMap<T> extends ParameterHandler<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        private final Method f187671a;

        /* JADX INFO: renamed from: b */
        private final int f187672b;

        /* JADX INFO: renamed from: c */
        private final Converter f187673c;

        /* JADX INFO: renamed from: d */
        private final boolean f187674d;

        FieldMap(Method method, int i3, Converter converter, boolean z2) {
            this.f187671a = method;
            this.f187672b = i3;
            this.f187673c = converter;
            this.f187674d = z2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo165477a(RequestBuilder requestBuilder, Map map) {
            if (map == null) {
                throw Utils.m165558p(this.f187671a, this.f187672b, "Field map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw Utils.m165558p(this.f187671a, this.f187672b, "Field map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw Utils.m165558p(this.f187671a, this.f187672b, "Field map contained null value for key '" + str + "'.", new Object[0]);
                }
                String str2 = (String) this.f187673c.convert(value);
                if (str2 == null) {
                    throw Utils.m165558p(this.f187671a, this.f187672b, "Field map value '" + value + "' converted to null by " + this.f187673c.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                requestBuilder.m165492a(str, str2, this.f187674d);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class Header<T> extends ParameterHandler<T> {

        /* JADX INFO: renamed from: a */
        private final String f187675a;

        /* JADX INFO: renamed from: b */
        private final Converter f187676b;

        /* JADX INFO: renamed from: c */
        private final boolean f187677c;

        Header(String str, Converter converter, boolean z2) {
            Objects.requireNonNull(str, "name == null");
            this.f187675a = str;
            this.f187676b = converter;
            this.f187677c = z2;
        }

        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: a */
        void mo165477a(RequestBuilder requestBuilder, Object obj) {
            String str;
            if (obj == null || (str = (String) this.f187676b.convert(obj)) == null) {
                return;
            }
            requestBuilder.m165493b(this.f187675a, str, this.f187677c);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static final class HeaderMap<T> extends ParameterHandler<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        private final Method f187678a;

        /* JADX INFO: renamed from: b */
        private final int f187679b;

        /* JADX INFO: renamed from: c */
        private final Converter f187680c;

        /* JADX INFO: renamed from: d */
        private final boolean f187681d;

        HeaderMap(Method method, int i3, Converter converter, boolean z2) {
            this.f187678a = method;
            this.f187679b = i3;
            this.f187680c = converter;
            this.f187681d = z2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo165477a(RequestBuilder requestBuilder, Map map) {
            if (map == null) {
                throw Utils.m165558p(this.f187678a, this.f187679b, "Header map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw Utils.m165558p(this.f187678a, this.f187679b, "Header map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw Utils.m165558p(this.f187678a, this.f187679b, "Header map contained null value for key '" + str + "'.", new Object[0]);
                }
                requestBuilder.m165493b(str, (String) this.f187680c.convert(value), this.f187681d);
            }
        }
    }

    static final class Headers extends ParameterHandler<okhttp3.Headers> {

        /* JADX INFO: renamed from: a */
        private final Method f187682a;

        /* JADX INFO: renamed from: b */
        private final int f187683b;

        Headers(Method method, int i3) {
            this.f187682a = method;
            this.f187683b = i3;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo165477a(RequestBuilder requestBuilder, okhttp3.Headers headers) {
            if (headers == null) {
                throw Utils.m165558p(this.f187682a, this.f187683b, "Headers parameter must not be null.", new Object[0]);
            }
            requestBuilder.m165494c(headers);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Part<T> extends ParameterHandler<T> {

        /* JADX INFO: renamed from: a */
        private final Method f187684a;

        /* JADX INFO: renamed from: b */
        private final int f187685b;

        /* JADX INFO: renamed from: c */
        private final okhttp3.Headers f187686c;

        /* JADX INFO: renamed from: d */
        private final Converter f187687d;

        Part(Method method, int i3, okhttp3.Headers headers, Converter converter) {
            this.f187684a = method;
            this.f187685b = i3;
            this.f187686c = headers;
            this.f187687d = converter;
        }

        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: a */
        void mo165477a(RequestBuilder requestBuilder, Object obj) {
            if (obj == null) {
                return;
            }
            try {
                requestBuilder.m165495d(this.f187686c, (RequestBody) this.f187687d.convert(obj));
            } catch (IOException e3) {
                throw Utils.m165558p(this.f187684a, this.f187685b, "Unable to convert " + obj + " to RequestBody", e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class PartMap<T> extends ParameterHandler<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        private final Method f187688a;

        /* JADX INFO: renamed from: b */
        private final int f187689b;

        /* JADX INFO: renamed from: c */
        private final Converter f187690c;

        /* JADX INFO: renamed from: d */
        private final String f187691d;

        PartMap(Method method, int i3, Converter converter, String str) {
            this.f187688a = method;
            this.f187689b = i3;
            this.f187690c = converter;
            this.f187691d = str;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo165477a(RequestBuilder requestBuilder, Map map) {
            if (map == null) {
                throw Utils.m165558p(this.f187688a, this.f187689b, "Part map was null.", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw Utils.m165558p(this.f187688a, this.f187689b, "Part map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw Utils.m165558p(this.f187688a, this.f187689b, "Part map contained null value for key '" + str + "'.", new Object[0]);
                }
                requestBuilder.m165495d(okhttp3.Headers.m161936of("Content-Disposition", "form-data; name=\"" + str + "\"", "Content-Transfer-Encoding", this.f187691d), (RequestBody) this.f187690c.convert(value));
            }
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    static final class Path<T> extends ParameterHandler<T> {

        /* JADX INFO: renamed from: a */
        private final Method f187692a;

        /* JADX INFO: renamed from: b */
        private final int f187693b;

        /* JADX INFO: renamed from: c */
        private final String f187694c;

        /* JADX INFO: renamed from: d */
        private final Converter f187695d;

        /* JADX INFO: renamed from: e */
        private final boolean f187696e;

        Path(Method method, int i3, String str, Converter converter, boolean z2) {
            this.f187692a = method;
            this.f187693b = i3;
            Objects.requireNonNull(str, "name == null");
            this.f187694c = str;
            this.f187695d = converter;
            this.f187696e = z2;
        }

        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: a */
        void mo165477a(RequestBuilder requestBuilder, Object obj) {
            if (obj != null) {
                requestBuilder.m165497f(this.f187694c, (String) this.f187695d.convert(obj), this.f187696e);
                return;
            }
            throw Utils.m165558p(this.f187692a, this.f187693b, "Path parameter \"" + this.f187694c + "\" value must not be null.", new Object[0]);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static final class Query<T> extends ParameterHandler<T> {

        /* JADX INFO: renamed from: a */
        private final String f187697a;

        /* JADX INFO: renamed from: b */
        private final Converter f187698b;

        /* JADX INFO: renamed from: c */
        private final boolean f187699c;

        Query(String str, Converter converter, boolean z2) {
            Objects.requireNonNull(str, "name == null");
            this.f187697a = str;
            this.f187698b = converter;
            this.f187699c = z2;
        }

        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: a */
        void mo165477a(RequestBuilder requestBuilder, Object obj) {
            String str;
            if (obj == null || (str = (String) this.f187698b.convert(obj)) == null) {
                return;
            }
            requestBuilder.m165498g(this.f187697a, str, this.f187699c);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class QueryMap<T> extends ParameterHandler<Map<String, T>> {

        /* JADX INFO: renamed from: a */
        private final Method f187700a;

        /* JADX INFO: renamed from: b */
        private final int f187701b;

        /* JADX INFO: renamed from: c */
        private final Converter f187702c;

        /* JADX INFO: renamed from: d */
        private final boolean f187703d;

        QueryMap(Method method, int i3, Converter converter, boolean z2) {
            this.f187700a = method;
            this.f187701b = i3;
            this.f187702c = converter;
            this.f187703d = z2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo165477a(RequestBuilder requestBuilder, Map map) {
            if (map == null) {
                throw Utils.m165558p(this.f187700a, this.f187701b, "Query map was null", new Object[0]);
            }
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (str == null) {
                    throw Utils.m165558p(this.f187700a, this.f187701b, "Query map contained null key.", new Object[0]);
                }
                Object value = entry.getValue();
                if (value == null) {
                    throw Utils.m165558p(this.f187700a, this.f187701b, "Query map contained null value for key '" + str + "'.", new Object[0]);
                }
                String str2 = (String) this.f187702c.convert(value);
                if (str2 == null) {
                    throw Utils.m165558p(this.f187700a, this.f187701b, "Query map value '" + value + "' converted to null by " + this.f187702c.getClass().getName() + " for key '" + str + "'.", new Object[0]);
                }
                requestBuilder.m165498g(str, str2, this.f187703d);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class QueryName<T> extends ParameterHandler<T> {

        /* JADX INFO: renamed from: a */
        private final Converter f187704a;

        /* JADX INFO: renamed from: b */
        private final boolean f187705b;

        QueryName(Converter converter, boolean z2) {
            this.f187704a = converter;
            this.f187705b = z2;
        }

        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: a */
        void mo165477a(RequestBuilder requestBuilder, Object obj) {
            if (obj == null) {
                return;
            }
            requestBuilder.m165498g((String) this.f187704a.convert(obj), null, this.f187705b);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    static final class RawPart extends ParameterHandler<MultipartBody.Part> {

        /* JADX INFO: renamed from: a */
        static final RawPart f187706a = new RawPart();

        private RawPart() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo165477a(RequestBuilder requestBuilder, MultipartBody.Part part) {
            if (part != null) {
                requestBuilder.m165496e(part);
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class RelativeUrl extends ParameterHandler<Object> {

        /* JADX INFO: renamed from: a */
        private final Method f187707a;

        /* JADX INFO: renamed from: b */
        private final int f187708b;

        RelativeUrl(Method method, int i3) {
            this.f187707a = method;
            this.f187708b = i3;
        }

        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: a */
        void mo165477a(RequestBuilder requestBuilder, Object obj) {
            if (obj == null) {
                throw Utils.m165558p(this.f187707a, this.f187708b, "@Url parameter is null.", new Object[0]);
            }
            requestBuilder.m165502m(obj);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class Tag<T> extends ParameterHandler<T> {

        /* JADX INFO: renamed from: a */
        final Class f187709a;

        Tag(Class cls) {
            this.f187709a = cls;
        }

        @Override // retrofit2.ParameterHandler
        /* JADX INFO: renamed from: a */
        void mo165477a(RequestBuilder requestBuilder, Object obj) {
            requestBuilder.m165499h(this.f187709a, obj);
        }
    }

    ParameterHandler() {
    }

    /* JADX INFO: renamed from: a */
    abstract void mo165477a(RequestBuilder requestBuilder, Object obj);

    /* JADX INFO: renamed from: b */
    final ParameterHandler m165478b() {
        return new ParameterHandler<Object>() { // from class: retrofit2.ParameterHandler.2
            @Override // retrofit2.ParameterHandler
            /* JADX INFO: renamed from: a */
            void mo165477a(RequestBuilder requestBuilder, Object obj) {
                if (obj == null) {
                    return;
                }
                int length = Array.getLength(obj);
                for (int i3 = 0; i3 < length; i3++) {
                    ParameterHandler.this.mo165477a(requestBuilder, Array.get(obj, i3));
                }
            }
        };
    }

    /* JADX INFO: renamed from: c */
    final ParameterHandler m165479c() {
        return new ParameterHandler<Iterable<T>>() { // from class: retrofit2.ParameterHandler.1
            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // retrofit2.ParameterHandler
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo165477a(RequestBuilder requestBuilder, Iterable iterable) {
                if (iterable == null) {
                    return;
                }
                Iterator<T> it = iterable.iterator();
                while (it.hasNext()) {
                    ParameterHandler.this.mo165477a(requestBuilder, it.next());
                }
            }
        };
    }
}
