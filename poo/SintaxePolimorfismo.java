package poo;
class Animal {
    public void emitirSom() {
        System.out.println("O animal emite um som");
    }
}

// sobrescrita
class Cachorro extends Animal {
    @Override
    public void emitirSom() {
        super.emitirSom();

        System.out.println("Au au!");
    }
}




// aproveitar o metodo da classe pai



class Cachorroo extends Animal {
    @Override
    public void emitirSom() {
        super.emitirSom();

        System.out.println("Au au!");
    }
}