DESCRIPTION = "Simple Hello World Dynamic Library"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://arith.c \
           file://1.c \
           file://mylib.h"

S= "${WORKDIR}"

do_compile() {

	${CC} -c -fPIC 1.c
	${CC} -c -fPIC arith.c
	${CC} ${LDFLAGS} -shared -Wl,-soname,libjay1.so.1 -o libjay1.so.1.0 *.o
}

do_install() {

	install -d ${D}${libdir}
	install -m 0755 libjay1.so.1.0 ${D}${libdir}
	ln -s libjay1.so.1.0 ${D}${libdir}/libjay1.so.1
	ln -s libjay1.so.1 ${D}${libdir}/libjay1.so
	install -d ${D}${includedir}
	install -m 0644 mylib.h ${D}${includedir}
}
