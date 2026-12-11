#!/bin/sh
# Atalho para Maven instalado localmente. O build Docker usa Maven na imagem.
exec mvn "$@"
