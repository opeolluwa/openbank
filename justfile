set shell := ["bash", "-cu"]

run:
    just -f customers/Justfile run

stop:
    just -f customers/Justfile stop
