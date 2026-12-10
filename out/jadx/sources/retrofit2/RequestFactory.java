package retrofit2;

import com.json.C13293am;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.Field;
import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.HEAD;
import retrofit2.http.HTTP;
import retrofit2.http.Header;
import retrofit2.http.HeaderMap;
import retrofit2.http.Multipart;
import retrofit2.http.OPTIONS;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Part;
import retrofit2.http.PartMap;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;
import retrofit2.http.QueryName;
import retrofit2.http.Tag;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes2.dex */
final class RequestFactory {

    /* JADX INFO: renamed from: a */
    private final Class f187728a;

    /* JADX INFO: renamed from: b */
    private final Method f187729b;

    /* JADX INFO: renamed from: c */
    private final HttpUrl f187730c;

    /* JADX INFO: renamed from: d */
    final String f187731d;

    /* JADX INFO: renamed from: e */
    private final String f187732e;

    /* JADX INFO: renamed from: f */
    private final Headers f187733f;

    /* JADX INFO: renamed from: g */
    private final MediaType f187734g;

    /* JADX INFO: renamed from: h */
    private final boolean f187735h;

    /* JADX INFO: renamed from: i */
    private final boolean f187736i;

    /* JADX INFO: renamed from: j */
    private final boolean f187737j;

    /* JADX INFO: renamed from: k */
    private final ParameterHandler[] f187738k;

    /* JADX INFO: renamed from: l */
    final boolean f187739l;

    /* JADX INFO: loaded from: classes.dex */
    static final class Builder {

        /* JADX INFO: renamed from: y */
        private static final Pattern f187740y = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

        /* JADX INFO: renamed from: z */
        private static final Pattern f187741z = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

        /* JADX INFO: renamed from: a */
        final Retrofit f187742a;

        /* JADX INFO: renamed from: b */
        final Class f187743b;

        /* JADX INFO: renamed from: c */
        final Method f187744c;

        /* JADX INFO: renamed from: d */
        final Annotation[] f187745d;

        /* JADX INFO: renamed from: e */
        final Annotation[][] f187746e;

        /* JADX INFO: renamed from: f */
        final Type[] f187747f;

        /* JADX INFO: renamed from: g */
        boolean f187748g;

        /* JADX INFO: renamed from: h */
        boolean f187749h;

        /* JADX INFO: renamed from: i */
        boolean f187750i;

        /* JADX INFO: renamed from: j */
        boolean f187751j;

        /* JADX INFO: renamed from: k */
        boolean f187752k;

        /* JADX INFO: renamed from: l */
        boolean f187753l;

        /* JADX INFO: renamed from: m */
        boolean f187754m;

        /* JADX INFO: renamed from: n */
        boolean f187755n;

        /* JADX INFO: renamed from: o */
        String f187756o;

        /* JADX INFO: renamed from: p */
        boolean f187757p;

        /* JADX INFO: renamed from: q */
        boolean f187758q;

        /* JADX INFO: renamed from: r */
        boolean f187759r;

        /* JADX INFO: renamed from: s */
        String f187760s;

        /* JADX INFO: renamed from: t */
        Headers f187761t;

        /* JADX INFO: renamed from: u */
        MediaType f187762u;

        /* JADX INFO: renamed from: v */
        Set f187763v;

        /* JADX INFO: renamed from: w */
        ParameterHandler[] f187764w;

        /* JADX INFO: renamed from: x */
        boolean f187765x;

        Builder(Retrofit retrofit, Class cls, Method method) {
            this.f187742a = retrofit;
            this.f187743b = cls;
            this.f187744c = method;
            this.f187745d = method.getAnnotations();
            this.f187747f = method.getGenericParameterTypes();
            this.f187746e = method.getParameterAnnotations();
        }

        /* JADX INFO: renamed from: a */
        private static Class m165505a(Class cls) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            return Short.TYPE == cls ? Short.class : cls;
        }

        /* JADX INFO: renamed from: c */
        private Headers m165506c(String[] strArr, boolean z2) {
            Headers.Builder builder = new Headers.Builder();
            for (String str : strArr) {
                int iIndexOf = str.indexOf(58);
                if (iIndexOf == -1 || iIndexOf == 0 || iIndexOf == str.length() - 1) {
                    throw Utils.m165556n(this.f187744c, "@Headers value must be in the form \"Name: Value\". Found: \"%s\"", str);
                }
                String strSubstring = str.substring(0, iIndexOf);
                String strTrim = str.substring(iIndexOf + 1).trim();
                if ("Content-Type".equalsIgnoreCase(strSubstring)) {
                    try {
                        this.f187762u = MediaType.get(strTrim);
                    } catch (IllegalArgumentException e3) {
                        throw Utils.m165557o(this.f187744c, e3, "Malformed content type: %s", strTrim);
                    }
                } else if (z2) {
                    builder.addUnsafeNonAscii(strSubstring, strTrim);
                } else {
                    builder.add(strSubstring, strTrim);
                }
            }
            return builder.build();
        }

        /* JADX INFO: renamed from: d */
        private void m165507d(String str, String str2, boolean z2) {
            String str3 = this.f187756o;
            if (str3 != null) {
                throw Utils.m165556n(this.f187744c, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
            }
            this.f187756o = str;
            this.f187757p = z2;
            if (str2.isEmpty()) {
                return;
            }
            int iIndexOf = str2.indexOf(63);
            if (iIndexOf != -1 && iIndexOf < str2.length() - 1) {
                String strSubstring = str2.substring(iIndexOf + 1);
                if (f187740y.matcher(strSubstring).find()) {
                    throw Utils.m165556n(this.f187744c, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", strSubstring);
                }
            }
            this.f187760s = str2;
            this.f187763v = m165511h(str2);
        }

        /* JADX INFO: renamed from: e */
        private void m165508e(Annotation annotation) {
            if (annotation instanceof DELETE) {
                m165507d("DELETE", ((DELETE) annotation).value(), false);
                return;
            }
            if (annotation instanceof GET) {
                m165507d(C13293am.f99294a, ((GET) annotation).value(), false);
                return;
            }
            if (annotation instanceof HEAD) {
                m165507d("HEAD", ((HEAD) annotation).value(), false);
                return;
            }
            if (annotation instanceof PATCH) {
                m165507d("PATCH", ((PATCH) annotation).value(), true);
                return;
            }
            if (annotation instanceof POST) {
                m165507d(C13293am.f99295b, ((POST) annotation).value(), true);
                return;
            }
            if (annotation instanceof PUT) {
                m165507d("PUT", ((PUT) annotation).value(), true);
                return;
            }
            if (annotation instanceof OPTIONS) {
                m165507d("OPTIONS", ((OPTIONS) annotation).value(), false);
                return;
            }
            if (annotation instanceof HTTP) {
                HTTP http = (HTTP) annotation;
                m165507d(http.method(), http.path(), http.hasBody());
                return;
            }
            if (annotation instanceof retrofit2.http.Headers) {
                retrofit2.http.Headers headers = (retrofit2.http.Headers) annotation;
                String[] strArrValue = headers.value();
                if (strArrValue.length == 0) {
                    throw Utils.m165556n(this.f187744c, "@Headers annotation is empty.", new Object[0]);
                }
                this.f187761t = m165506c(strArrValue, headers.allowUnsafeNonAsciiValues());
                return;
            }
            if (annotation instanceof Multipart) {
                if (this.f187758q) {
                    throw Utils.m165556n(this.f187744c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f187759r = true;
            } else if (annotation instanceof FormUrlEncoded) {
                if (this.f187759r) {
                    throw Utils.m165556n(this.f187744c, "Only one encoding annotation is allowed.", new Object[0]);
                }
                this.f187758q = true;
            }
        }

        /* JADX INFO: renamed from: f */
        private ParameterHandler m165509f(int i3, Type type, Annotation[] annotationArr, boolean z2) {
            ParameterHandler parameterHandler;
            if (annotationArr != null) {
                parameterHandler = null;
                for (Annotation annotation : annotationArr) {
                    ParameterHandler parameterHandlerM165510g = m165510g(i3, type, annotationArr, annotation);
                    if (parameterHandlerM165510g != null) {
                        if (parameterHandler != null) {
                            throw Utils.m165558p(this.f187744c, i3, "Multiple Retrofit annotations found, only one allowed.", new Object[0]);
                        }
                        parameterHandler = parameterHandlerM165510g;
                    }
                }
            } else {
                parameterHandler = null;
            }
            if (parameterHandler != null) {
                return parameterHandler;
            }
            if (z2) {
                try {
                    if (Utils.m165550h(type) == Continuation.class) {
                        this.f187765x = true;
                        return null;
                    }
                } catch (NoClassDefFoundError unused) {
                }
            }
            throw Utils.m165558p(this.f187744c, i3, "No Retrofit annotation found.", new Object[0]);
        }

        /* JADX INFO: renamed from: g */
        private ParameterHandler m165510g(int i3, Type type, Annotation[] annotationArr, Annotation annotation) {
            if (annotation instanceof Url) {
                m165513j(i3, type);
                if (this.f187755n) {
                    throw Utils.m165558p(this.f187744c, i3, "Multiple @Url method annotations found.", new Object[0]);
                }
                if (this.f187751j) {
                    throw Utils.m165558p(this.f187744c, i3, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f187752k) {
                    throw Utils.m165558p(this.f187744c, i3, "A @Url parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f187753l) {
                    throw Utils.m165558p(this.f187744c, i3, "A @Url parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f187754m) {
                    throw Utils.m165558p(this.f187744c, i3, "A @Url parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f187760s != null) {
                    throw Utils.m165558p(this.f187744c, i3, "@Url cannot be used with @%s URL", this.f187756o);
                }
                this.f187755n = true;
                if (type == HttpUrl.class || type == String.class || type == URI.class || ((type instanceof Class) && "android.net.Uri".equals(((Class) type).getName()))) {
                    return new ParameterHandler.RelativeUrl(this.f187744c, i3);
                }
                throw Utils.m165558p(this.f187744c, i3, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type.", new Object[0]);
            }
            if (annotation instanceof Path) {
                m165513j(i3, type);
                if (this.f187752k) {
                    throw Utils.m165558p(this.f187744c, i3, "A @Path parameter must not come after a @Query.", new Object[0]);
                }
                if (this.f187753l) {
                    throw Utils.m165558p(this.f187744c, i3, "A @Path parameter must not come after a @QueryName.", new Object[0]);
                }
                if (this.f187754m) {
                    throw Utils.m165558p(this.f187744c, i3, "A @Path parameter must not come after a @QueryMap.", new Object[0]);
                }
                if (this.f187755n) {
                    throw Utils.m165558p(this.f187744c, i3, "@Path parameters may not be used with @Url.", new Object[0]);
                }
                if (this.f187760s == null) {
                    throw Utils.m165558p(this.f187744c, i3, "@Path can only be used with relative url on @%s", this.f187756o);
                }
                this.f187751j = true;
                Path path = (Path) annotation;
                String strValue = path.value();
                m165512i(i3, strValue);
                return new ParameterHandler.Path(this.f187744c, i3, strValue, this.f187742a.m165533i(type, annotationArr), path.encoded());
            }
            if (annotation instanceof Query) {
                m165513j(i3, type);
                Query query = (Query) annotation;
                String strValue2 = query.value();
                boolean zEncoded = query.encoded();
                Class clsM165550h = Utils.m165550h(type);
                this.f187752k = true;
                if (!Iterable.class.isAssignableFrom(clsM165550h)) {
                    return clsM165550h.isArray() ? new ParameterHandler.Query(strValue2, this.f187742a.m165533i(m165505a(clsM165550h.getComponentType()), annotationArr), zEncoded).m165478b() : new ParameterHandler.Query(strValue2, this.f187742a.m165533i(type, annotationArr), zEncoded);
                }
                if (type instanceof ParameterizedType) {
                    return new ParameterHandler.Query(strValue2, this.f187742a.m165533i(Utils.m165549g(0, (ParameterizedType) type), annotationArr), zEncoded).m165479c();
                }
                throw Utils.m165558p(this.f187744c, i3, clsM165550h.getSimpleName() + " must include generic type (e.g., " + clsM165550h.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof QueryName) {
                m165513j(i3, type);
                boolean zEncoded2 = ((QueryName) annotation).encoded();
                Class clsM165550h2 = Utils.m165550h(type);
                this.f187753l = true;
                if (!Iterable.class.isAssignableFrom(clsM165550h2)) {
                    return clsM165550h2.isArray() ? new ParameterHandler.QueryName(this.f187742a.m165533i(m165505a(clsM165550h2.getComponentType()), annotationArr), zEncoded2).m165478b() : new ParameterHandler.QueryName(this.f187742a.m165533i(type, annotationArr), zEncoded2);
                }
                if (type instanceof ParameterizedType) {
                    return new ParameterHandler.QueryName(this.f187742a.m165533i(Utils.m165549g(0, (ParameterizedType) type), annotationArr), zEncoded2).m165479c();
                }
                throw Utils.m165558p(this.f187744c, i3, clsM165550h2.getSimpleName() + " must include generic type (e.g., " + clsM165550h2.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof QueryMap) {
                m165513j(i3, type);
                Class clsM165550h3 = Utils.m165550h(type);
                this.f187754m = true;
                if (!Map.class.isAssignableFrom(clsM165550h3)) {
                    throw Utils.m165558p(this.f187744c, i3, "@QueryMap parameter type must be Map.", new Object[0]);
                }
                Type typeM165551i = Utils.m165551i(type, clsM165550h3, Map.class);
                if (!(typeM165551i instanceof ParameterizedType)) {
                    throw Utils.m165558p(this.f187744c, i3, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType = (ParameterizedType) typeM165551i;
                Type typeM165549g = Utils.m165549g(0, parameterizedType);
                if (String.class == typeM165549g) {
                    return new ParameterHandler.QueryMap(this.f187744c, i3, this.f187742a.m165533i(Utils.m165549g(1, parameterizedType), annotationArr), ((QueryMap) annotation).encoded());
                }
                throw Utils.m165558p(this.f187744c, i3, "@QueryMap keys must be of type String: " + typeM165549g, new Object[0]);
            }
            if (annotation instanceof Header) {
                m165513j(i3, type);
                Header header = (Header) annotation;
                String strValue3 = header.value();
                Class clsM165550h4 = Utils.m165550h(type);
                if (!Iterable.class.isAssignableFrom(clsM165550h4)) {
                    return clsM165550h4.isArray() ? new ParameterHandler.Header(strValue3, this.f187742a.m165533i(m165505a(clsM165550h4.getComponentType()), annotationArr), header.allowUnsafeNonAsciiValues()).m165478b() : new ParameterHandler.Header(strValue3, this.f187742a.m165533i(type, annotationArr), header.allowUnsafeNonAsciiValues());
                }
                if (type instanceof ParameterizedType) {
                    return new ParameterHandler.Header(strValue3, this.f187742a.m165533i(Utils.m165549g(0, (ParameterizedType) type), annotationArr), header.allowUnsafeNonAsciiValues()).m165479c();
                }
                throw Utils.m165558p(this.f187744c, i3, clsM165550h4.getSimpleName() + " must include generic type (e.g., " + clsM165550h4.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof HeaderMap) {
                if (type == Headers.class) {
                    return new ParameterHandler.Headers(this.f187744c, i3);
                }
                m165513j(i3, type);
                Class clsM165550h5 = Utils.m165550h(type);
                if (!Map.class.isAssignableFrom(clsM165550h5)) {
                    throw Utils.m165558p(this.f187744c, i3, "@HeaderMap parameter type must be Map or Headers.", new Object[0]);
                }
                Type typeM165551i2 = Utils.m165551i(type, clsM165550h5, Map.class);
                if (!(typeM165551i2 instanceof ParameterizedType)) {
                    throw Utils.m165558p(this.f187744c, i3, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType2 = (ParameterizedType) typeM165551i2;
                Type typeM165549g2 = Utils.m165549g(0, parameterizedType2);
                if (String.class == typeM165549g2) {
                    return new ParameterHandler.HeaderMap(this.f187744c, i3, this.f187742a.m165533i(Utils.m165549g(1, parameterizedType2), annotationArr), ((HeaderMap) annotation).allowUnsafeNonAsciiValues());
                }
                throw Utils.m165558p(this.f187744c, i3, "@HeaderMap keys must be of type String: " + typeM165549g2, new Object[0]);
            }
            if (annotation instanceof Field) {
                m165513j(i3, type);
                if (!this.f187758q) {
                    throw Utils.m165558p(this.f187744c, i3, "@Field parameters can only be used with form encoding.", new Object[0]);
                }
                Field field = (Field) annotation;
                String strValue4 = field.value();
                boolean zEncoded3 = field.encoded();
                this.f187748g = true;
                Class clsM165550h6 = Utils.m165550h(type);
                if (!Iterable.class.isAssignableFrom(clsM165550h6)) {
                    return clsM165550h6.isArray() ? new ParameterHandler.Field(strValue4, this.f187742a.m165533i(m165505a(clsM165550h6.getComponentType()), annotationArr), zEncoded3).m165478b() : new ParameterHandler.Field(strValue4, this.f187742a.m165533i(type, annotationArr), zEncoded3);
                }
                if (type instanceof ParameterizedType) {
                    return new ParameterHandler.Field(strValue4, this.f187742a.m165533i(Utils.m165549g(0, (ParameterizedType) type), annotationArr), zEncoded3).m165479c();
                }
                throw Utils.m165558p(this.f187744c, i3, clsM165550h6.getSimpleName() + " must include generic type (e.g., " + clsM165550h6.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof FieldMap) {
                m165513j(i3, type);
                if (!this.f187758q) {
                    throw Utils.m165558p(this.f187744c, i3, "@FieldMap parameters can only be used with form encoding.", new Object[0]);
                }
                Class clsM165550h7 = Utils.m165550h(type);
                if (!Map.class.isAssignableFrom(clsM165550h7)) {
                    throw Utils.m165558p(this.f187744c, i3, "@FieldMap parameter type must be Map.", new Object[0]);
                }
                Type typeM165551i3 = Utils.m165551i(type, clsM165550h7, Map.class);
                if (!(typeM165551i3 instanceof ParameterizedType)) {
                    throw Utils.m165558p(this.f187744c, i3, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType3 = (ParameterizedType) typeM165551i3;
                Type typeM165549g3 = Utils.m165549g(0, parameterizedType3);
                if (String.class == typeM165549g3) {
                    Converter converterM165533i = this.f187742a.m165533i(Utils.m165549g(1, parameterizedType3), annotationArr);
                    this.f187748g = true;
                    return new ParameterHandler.FieldMap(this.f187744c, i3, converterM165533i, ((FieldMap) annotation).encoded());
                }
                throw Utils.m165558p(this.f187744c, i3, "@FieldMap keys must be of type String: " + typeM165549g3, new Object[0]);
            }
            if (annotation instanceof Part) {
                m165513j(i3, type);
                if (!this.f187759r) {
                    throw Utils.m165558p(this.f187744c, i3, "@Part parameters can only be used with multipart encoding.", new Object[0]);
                }
                Part part = (Part) annotation;
                this.f187749h = true;
                String strValue5 = part.value();
                Class clsM165550h8 = Utils.m165550h(type);
                if (strValue5.isEmpty()) {
                    if (!Iterable.class.isAssignableFrom(clsM165550h8)) {
                        if (clsM165550h8.isArray()) {
                            if (MultipartBody.Part.class.isAssignableFrom(clsM165550h8.getComponentType())) {
                                return ParameterHandler.RawPart.f187706a.m165478b();
                            }
                            throw Utils.m165558p(this.f187744c, i3, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                        }
                        if (MultipartBody.Part.class.isAssignableFrom(clsM165550h8)) {
                            return ParameterHandler.RawPart.f187706a;
                        }
                        throw Utils.m165558p(this.f187744c, i3, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    if (type instanceof ParameterizedType) {
                        if (MultipartBody.Part.class.isAssignableFrom(Utils.m165550h(Utils.m165549g(0, (ParameterizedType) type)))) {
                            return ParameterHandler.RawPart.f187706a.m165479c();
                        }
                        throw Utils.m165558p(this.f187744c, i3, "@Part annotation must supply a name or use MultipartBody.Part parameter type.", new Object[0]);
                    }
                    throw Utils.m165558p(this.f187744c, i3, clsM165550h8.getSimpleName() + " must include generic type (e.g., " + clsM165550h8.getSimpleName() + "<String>)", new Object[0]);
                }
                Headers headersM161936of = Headers.m161936of("Content-Disposition", "form-data; name=\"" + strValue5 + "\"", "Content-Transfer-Encoding", part.encoding());
                if (!Iterable.class.isAssignableFrom(clsM165550h8)) {
                    if (!clsM165550h8.isArray()) {
                        if (MultipartBody.Part.class.isAssignableFrom(clsM165550h8)) {
                            throw Utils.m165558p(this.f187744c, i3, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                        }
                        return new ParameterHandler.Part(this.f187744c, i3, headersM161936of, this.f187742a.m165531g(type, annotationArr, this.f187745d));
                    }
                    Class clsM165505a = m165505a(clsM165550h8.getComponentType());
                    if (MultipartBody.Part.class.isAssignableFrom(clsM165505a)) {
                        throw Utils.m165558p(this.f187744c, i3, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new ParameterHandler.Part(this.f187744c, i3, headersM161936of, this.f187742a.m165531g(clsM165505a, annotationArr, this.f187745d)).m165478b();
                }
                if (type instanceof ParameterizedType) {
                    Type typeM165549g4 = Utils.m165549g(0, (ParameterizedType) type);
                    if (MultipartBody.Part.class.isAssignableFrom(Utils.m165550h(typeM165549g4))) {
                        throw Utils.m165558p(this.f187744c, i3, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation.", new Object[0]);
                    }
                    return new ParameterHandler.Part(this.f187744c, i3, headersM161936of, this.f187742a.m165531g(typeM165549g4, annotationArr, this.f187745d)).m165479c();
                }
                throw Utils.m165558p(this.f187744c, i3, clsM165550h8.getSimpleName() + " must include generic type (e.g., " + clsM165550h8.getSimpleName() + "<String>)", new Object[0]);
            }
            if (annotation instanceof PartMap) {
                m165513j(i3, type);
                if (!this.f187759r) {
                    throw Utils.m165558p(this.f187744c, i3, "@PartMap parameters can only be used with multipart encoding.", new Object[0]);
                }
                this.f187749h = true;
                Class clsM165550h9 = Utils.m165550h(type);
                if (!Map.class.isAssignableFrom(clsM165550h9)) {
                    throw Utils.m165558p(this.f187744c, i3, "@PartMap parameter type must be Map.", new Object[0]);
                }
                Type typeM165551i4 = Utils.m165551i(type, clsM165550h9, Map.class);
                if (!(typeM165551i4 instanceof ParameterizedType)) {
                    throw Utils.m165558p(this.f187744c, i3, "Map must include generic types (e.g., Map<String, String>)", new Object[0]);
                }
                ParameterizedType parameterizedType4 = (ParameterizedType) typeM165551i4;
                Type typeM165549g5 = Utils.m165549g(0, parameterizedType4);
                if (String.class == typeM165549g5) {
                    Type typeM165549g6 = Utils.m165549g(1, parameterizedType4);
                    if (MultipartBody.Part.class.isAssignableFrom(Utils.m165550h(typeM165549g6))) {
                        throw Utils.m165558p(this.f187744c, i3, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead.", new Object[0]);
                    }
                    return new ParameterHandler.PartMap(this.f187744c, i3, this.f187742a.m165531g(typeM165549g6, annotationArr, this.f187745d), ((PartMap) annotation).encoding());
                }
                throw Utils.m165558p(this.f187744c, i3, "@PartMap keys must be of type String: " + typeM165549g5, new Object[0]);
            }
            if (annotation instanceof Body) {
                m165513j(i3, type);
                if (this.f187758q || this.f187759r) {
                    throw Utils.m165558p(this.f187744c, i3, "@Body parameters cannot be used with form or multi-part encoding.", new Object[0]);
                }
                if (this.f187750i) {
                    throw Utils.m165558p(this.f187744c, i3, "Multiple @Body method annotations found.", new Object[0]);
                }
                try {
                    Converter converterM165531g = this.f187742a.m165531g(type, annotationArr, this.f187745d);
                    this.f187750i = true;
                    return new ParameterHandler.Body(this.f187744c, i3, converterM165531g);
                } catch (RuntimeException e3) {
                    throw Utils.m165559q(this.f187744c, e3, i3, "Unable to create @Body converter for %s", type);
                }
            }
            if (!(annotation instanceof Tag)) {
                return null;
            }
            m165513j(i3, type);
            Class clsM165550h10 = Utils.m165550h(type);
            for (int i4 = i3 - 1; i4 >= 0; i4--) {
                ParameterHandler parameterHandler = this.f187764w[i4];
                if ((parameterHandler instanceof ParameterHandler.Tag) && ((ParameterHandler.Tag) parameterHandler).f187709a.equals(clsM165550h10)) {
                    throw Utils.m165558p(this.f187744c, i3, "@Tag type " + clsM165550h10.getName() + " is duplicate of " + Platform.f187711b.mo165487a(this.f187744c, i4) + " and would always overwrite its value.", new Object[0]);
                }
            }
            return new ParameterHandler.Tag(clsM165550h10);
        }

        /* JADX INFO: renamed from: h */
        static Set m165511h(String str) {
            Matcher matcher = f187740y.matcher(str);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (matcher.find()) {
                linkedHashSet.add(matcher.group(1));
            }
            return linkedHashSet;
        }

        /* JADX INFO: renamed from: i */
        private void m165512i(int i3, String str) {
            if (!f187741z.matcher(str).matches()) {
                throw Utils.m165558p(this.f187744c, i3, "@Path parameter name must match %s. Found: %s", f187740y.pattern(), str);
            }
            if (!this.f187763v.contains(str)) {
                throw Utils.m165558p(this.f187744c, i3, "URL \"%s\" does not contain \"{%s}\".", this.f187760s, str);
            }
        }

        /* JADX INFO: renamed from: j */
        private void m165513j(int i3, Type type) {
            if (Utils.m165552j(type)) {
                throw Utils.m165558p(this.f187744c, i3, "Parameter type must not include a type variable or wildcard: %s", type);
            }
        }

        /* JADX INFO: renamed from: b */
        RequestFactory m165514b() {
            for (Annotation annotation : this.f187745d) {
                m165508e(annotation);
            }
            if (this.f187756o == null) {
                throw Utils.m165556n(this.f187744c, "HTTP method annotation is required (e.g., @GET, @POST, etc.).", new Object[0]);
            }
            if (!this.f187757p) {
                if (this.f187759r) {
                    throw Utils.m165556n(this.f187744c, "Multipart can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
                if (this.f187758q) {
                    throw Utils.m165556n(this.f187744c, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST).", new Object[0]);
                }
            }
            int length = this.f187746e.length;
            this.f187764w = new ParameterHandler[length];
            int i3 = length - 1;
            int i4 = 0;
            while (i4 < length) {
                this.f187764w[i4] = m165509f(i4, this.f187747f[i4], this.f187746e[i4], i4 == i3);
                i4++;
            }
            if (this.f187760s == null && !this.f187755n) {
                throw Utils.m165556n(this.f187744c, "Missing either @%s URL or @Url parameter.", this.f187756o);
            }
            boolean z2 = this.f187758q;
            if (!z2 && !this.f187759r && !this.f187757p && this.f187750i) {
                throw Utils.m165556n(this.f187744c, "Non-body HTTP method cannot contain @Body.", new Object[0]);
            }
            if (z2 && !this.f187748g) {
                throw Utils.m165556n(this.f187744c, "Form-encoded method must contain at least one @Field.", new Object[0]);
            }
            if (!this.f187759r || this.f187749h) {
                return new RequestFactory(this);
            }
            throw Utils.m165556n(this.f187744c, "Multipart method must contain at least one @Part.", new Object[0]);
        }
    }

    RequestFactory(Builder builder) {
        this.f187728a = builder.f187743b;
        this.f187729b = builder.f187744c;
        this.f187730c = builder.f187742a.f187771c;
        this.f187731d = builder.f187756o;
        this.f187732e = builder.f187760s;
        this.f187733f = builder.f187761t;
        this.f187734g = builder.f187762u;
        this.f187735h = builder.f187757p;
        this.f187736i = builder.f187758q;
        this.f187737j = builder.f187759r;
        this.f187738k = builder.f187764w;
        this.f187739l = builder.f187765x;
    }

    /* JADX INFO: renamed from: b */
    static RequestFactory m165503b(Retrofit retrofit, Class cls, Method method) {
        return new Builder(retrofit, cls, method).m165514b();
    }

    /* JADX INFO: renamed from: a */
    Request m165504a(Object obj, Object[] objArr) {
        ParameterHandler[] parameterHandlerArr = this.f187738k;
        int length = objArr.length;
        if (length != parameterHandlerArr.length) {
            throw new IllegalArgumentException("Argument count (" + length + ") doesn't match expected count (" + parameterHandlerArr.length + ")");
        }
        RequestBuilder requestBuilder = new RequestBuilder(this.f187731d, this.f187730c, this.f187732e, this.f187733f, this.f187734g, this.f187735h, this.f187736i, this.f187737j);
        if (this.f187739l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i3 = 0; i3 < length; i3++) {
            arrayList.add(objArr[i3]);
            parameterHandlerArr[i3].mo165477a(requestBuilder, objArr[i3]);
        }
        return requestBuilder.m165500k().tag(Invocation.class, new Invocation(this.f187728a, obj, this.f187729b, arrayList)).build();
    }
}
