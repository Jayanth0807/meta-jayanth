DESCRIPTION = "Simple Hello World Static Library"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://arith.c \
           file://1.c \
	   file://mylib.h"

S= "${WORKDIR}"

do_compile() {

	${CC} 1.c -c 1.o
	${CC} arith.c -c arith.o
	${AR} rcs libjay.a 1.o arith.o 
}


do_install() {

	install -d ${D}${libdir}
	install -m 0755 libjay.a ${D}${libdir}
	install -d ${D}${includedir}
	install -m 0644 mylib.h ${D}${includedir}
}

ALLOW_EMPTY_${PN} = "1"
