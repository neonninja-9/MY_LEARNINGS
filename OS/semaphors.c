typedef struct
{
    int s;


}semaphor;

int wait(){

}
int signal(){
        s.s++;


}
int main(){
    semaphor s1;
    s1.s = 1;
    while (s1.s == 1);




    return 0;
}
void producer(semaphor *s) {
    while (1) {
        // wait
        while (s->s <= 0);
        s->s--;

        // critical section
        printf("Producer entered\n");

        // signal
        s->s++;
    }
}

void consumer(semaphor *s) {
    while (1) {
        // wait
        while (s->s <= 0);
        s->s--;

        // critical section
        printf("Consumer entered\n");

        // signal
        s->s++;
    }
}
